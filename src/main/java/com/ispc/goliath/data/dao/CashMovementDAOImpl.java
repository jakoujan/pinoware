/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.filter.CashMovementFilter;
import com.ispc.goliath.data.view.CashMovementView;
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

public class CashMovementDAOImpl implements ExtendedCashMovementDAO {

    @PersistenceContext
    private EntityManager manager;

    @Override
    public List<CashMovementView> findByFilter(CashMovementFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<CashMovementView> criteria = builder.createQuery(CashMovementView.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<CashMovementView> root = criteria.from(CashMovementView.class);
        if (filter.getEntity().getUserId() != null) {
            predicates.add(builder.equal(root.get("userId"), filter.getEntity().getUserId()));
        }
        if (filter.getEntity().getMovementTypeId() != null) {
            predicates.add(builder.equal(root.get("movementTypeId"), filter.getEntity().getMovementTypeId()));
        }
        if (filter.getEntity().getPaymentMethodId() != null) {
            predicates.add(builder.equal(root.get("paymentMethodId"), filter.getEntity().getPaymentMethodId()));
        }
        if (filter.getStartDate() != null && filter.getEndDate() != null) {
            predicates.add(builder.between(root.<Date>get("movementDate"), filter.getStartDate(), filter.getEndDate()));
        }
        if (filter.getEntity().getActive() != null) {
            predicates.add(builder.equal(root.get("active"), filter.getEntity().getActive()));
        }
        Predicate[] pa = new Predicate[predicates.size()];
        criteria.orderBy(builder.asc(root.get("id")));
        CriteriaQuery<CashMovementView> where = criteria.where(builder.and(predicates.toArray(pa)));
        TypedQuery<CashMovementView> tq = manager.createQuery(where);
        if (filter.isPageable()) {
            tq.setFirstResult(filter.getPage() * filter.getRows());
            tq.setMaxResults(filter.getRows());
        }
        return tq.getResultList();
    }

    @Override
    public Long count(CashMovementFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Long> criteria = builder.createQuery(Long.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<CashMovementView> root = criteria.from(CashMovementView.class);
        if (filter.getEntity().getUserId() != null) {
            predicates.add(builder.equal(root.get("userId"), filter.getEntity().getUserId()));
        }
        if (filter.getEntity().getMovementTypeId() != null) {
            predicates.add(builder.equal(root.get("movementTypeId"), filter.getEntity().getMovementTypeId()));
        }
        if (filter.getEntity().getPaymentMethodId() != null) {
            predicates.add(builder.equal(root.get("paymentMethodId"), filter.getEntity().getPaymentMethodId()));
        }
        if (filter.getStartDate() != null && filter.getEndDate() != null) {
            predicates.add(builder.between(root.<Date>get("movementDate"), filter.getStartDate(), filter.getEndDate()));
        }
        if (filter.getEntity().getActive() != null) {
            predicates.add(builder.equal(root.get("active"), filter.getEntity().getActive()));
        }
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<Long> where = criteria.select(builder.count(root)).where(builder.and(predicates.toArray(pa)));
        return manager.createQuery(where).getSingleResult();
    }

}
