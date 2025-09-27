/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.filter.CurrentStockFilter;
import com.ispc.goliath.data.view.CurrentStock;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

public class StockDAOImpl implements ExtendedStockDAO {

    @PersistenceContext
    private EntityManager manager;

    @Override
    public Iterable<CurrentStock> findByFilter(CurrentStockFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<CurrentStock> criteria = builder.createQuery(CurrentStock.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<CurrentStock> root = criteria.from(CurrentStock.class);
        if (filter.getEntity().getShortDescription() != null && !filter.getEntity().getShortDescription().isEmpty()) {
            predicates.add(builder.like(root.get("shortDescription"), "%" + filter.getEntity().getShortDescription() + "%"));
        }
        if (filter.isNoStock()) {
            predicates.add(builder.isNull(root.get("currentStock")));
        }
        predicates.add(builder.equal(root.get("active"), Boolean.TRUE));
        predicates.add(builder.equal(root.get("editable"), Boolean.TRUE));
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<CurrentStock> where = criteria.where(builder.and(predicates.toArray(pa)));
        TypedQuery<CurrentStock> tq = manager.createQuery(where);
        if (filter.isPageable()) {
            tq.setFirstResult(filter.getPage() * filter.getRows());
            tq.setMaxResults(filter.getRows());
        }
        return tq.getResultList();
    }

    @Override
    public Long count(CurrentStockFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Long> criteria = builder.createQuery(Long.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<CurrentStock> root = criteria.from(CurrentStock.class);
         if (filter.getEntity().getShortDescription() != null && !filter.getEntity().getShortDescription().isEmpty()) {
            predicates.add(builder.like(root.get("shortDescription"), "%" + filter.getEntity().getShortDescription() + "%"));
        }

        if (filter.isNoStock()) {
            predicates.add(builder.isNull(root.get("currentStock")));
            
        }
        predicates.add(builder.equal(root.get("active"), Boolean.TRUE));
        predicates.add(builder.equal(root.get("editable"), Boolean.TRUE));
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<Long> where = criteria.select(builder.count(root)).where(builder.and(predicates.toArray(pa)));
        return manager.createQuery(where).getSingleResult();
    }

}
