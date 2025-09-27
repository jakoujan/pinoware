/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.filter.StockMovementDetailFilter;
import com.ispc.goliath.data.view.StockMovementDetail;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

public class StockMovementDetailDAOImpl implements ExtendedStockMovementDetailDAO {

    @PersistenceContext
    private EntityManager manager;

    @Override
    public List<StockMovementDetail> filter(StockMovementDetailFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<StockMovementDetail> criteria = builder.createQuery(StockMovementDetail.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<StockMovementDetail> root = criteria.from(StockMovementDetail.class);
        if (filter.getEntity().getStockId() != null) {
            predicates.add(builder.equal(root.get("stockId"), filter.getEntity().getStockId()));
        }
        if (filter.getEntity().getUserId() != null) {
            predicates.add(builder.equal(root.get("userId"), filter.getEntity().getUserId()));
        }
        if (filter.getEntity().getMovementType() != null) {
            predicates.add(builder.equal(root.get("movementType"), filter.getEntity().getMovementType()));
        }
        if (filter.getStartDate() != null && filter.getEndDate() != null) {
            predicates.add(builder.between(root.<Date>get("movementDate"), filter.getStartDate(), filter.getEndDate()));
        }

        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<StockMovementDetail> where = criteria.where(builder.and(predicates.toArray(pa)));
        TypedQuery<StockMovementDetail> tq = manager.createQuery(where);
        tq.setFirstResult(filter.getPage() * filter.getRows());
        tq.setMaxResults(filter.getRows());
        return tq.getResultList();
    }

    @Override
    public Long count(StockMovementDetailFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Long> criteria = builder.createQuery(Long.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<StockMovementDetail> root = criteria.from(StockMovementDetail.class);
        if (filter.getEntity().getStockId() != null) {
            predicates.add(builder.equal(root.get("stockId"), filter.getEntity().getStockId()));
        }
        if (filter.getEntity().getMovementType() != null) {
            predicates.add(builder.equal(root.get("movementType"), filter.getEntity().getMovementType()));
        }
        if (filter.getEntity().getUserId() != null) {
            predicates.add(builder.equal(root.get("userId"), filter.getEntity().getUserId()));
        }
        if (filter.getStartDate() != null && filter.getEndDate() != null) {
            predicates.add(builder.between(root.<Date>get("movementDate"), filter.getStartDate(), filter.getEndDate()));
        }
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<Long> where = criteria.select(builder.count(root)).where(builder.and(predicates.toArray(pa)));
        return manager.createQuery(where).getSingleResult();
    }

}
