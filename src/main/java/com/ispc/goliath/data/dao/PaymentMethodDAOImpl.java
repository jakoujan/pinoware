/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.PaymentMethod;
import com.ispc.goliath.data.filter.PaymentMethodFilter;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

public class PaymentMethodDAOImpl implements ExtendedPaymentMethodDAO {

    @PersistenceContext
    private EntityManager manager;

    @Override
    public List<PaymentMethod> findByFilter(PaymentMethodFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<PaymentMethod> criteria = builder.createQuery(PaymentMethod.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<PaymentMethod> root = criteria.from(PaymentMethod.class);
        if (filter.getEntity().getPaymentMethod()!= null && !filter.getEntity().getPaymentMethod().isEmpty()) {
            predicates.add(builder.like(builder.upper(root.get("paymentMethod")), filter.getEntity().getPaymentMethod().toUpperCase().trim() + "%"));
        }
        predicates.add(builder.equal(root.get("active"), Boolean.TRUE));
        criteria.orderBy(builder.asc(root.get("id")));
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<PaymentMethod> where = criteria.where(builder.and(predicates.toArray(pa)));
        TypedQuery<PaymentMethod> tq = manager.createQuery(where);
        tq.setFirstResult(filter.getPage() * filter.getRows());
        tq.setMaxResults(filter.getRows());
        return tq.getResultList();
    }

    @Override
    public Long count(PaymentMethodFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Long> criteria = builder.createQuery(Long.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<PaymentMethod> root = criteria.from(PaymentMethod.class);
        if (filter.getEntity().getPaymentMethod()!= null && !filter.getEntity().getPaymentMethod().isEmpty()) {
            predicates.add(builder.like(builder.upper(root.get("paymentMethod")), filter.getEntity().getPaymentMethod().toUpperCase().trim() + "%"));
        }
        predicates.add(builder.equal(root.get("active"), Boolean.TRUE));
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<Long> where = criteria.select(builder.count(root)).where(builder.and(predicates.toArray(pa)));
        return manager.createQuery(where).getSingleResult();
    }

}
