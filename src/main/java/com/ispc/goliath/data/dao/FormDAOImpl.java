/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Form;
import com.ispc.goliath.data.filter.FormFilter;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

public class FormDAOImpl implements ExtendedFormDAO {

    @PersistenceContext
    private EntityManager manager;

    @Override
    public List<Form> findByFilter(FormFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Form> criteria = builder.createQuery(Form.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<Form> root = criteria.from(Form.class);
        if (filter.getEntity().getForm()!= null && !filter.getEntity().getForm().isEmpty()) {
            predicates.add(builder.like(builder.upper(root.get("form")), filter.getEntity().getForm().toUpperCase().trim() + "%"));
        }
        predicates.add(builder.equal(root.get("active"), Boolean.TRUE));
        criteria.orderBy(builder.asc(root.get("id")));
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<Form> where = criteria.where(builder.and(predicates.toArray(pa)));
        TypedQuery<Form> tq = manager.createQuery(where);
        tq.setFirstResult(filter.getPage() * filter.getRows());
        tq.setMaxResults(filter.getRows());
        return tq.getResultList();
    }

    @Override
    public Long count(FormFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Long> criteria = builder.createQuery(Long.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<Form> root = criteria.from(Form.class);
        if (filter.getEntity().getForm()!= null && !filter.getEntity().getForm().isEmpty()) {
            predicates.add(builder.like(builder.upper(root.get("form")), filter.getEntity().getForm().toUpperCase().trim() + "%"));
        }
        predicates.add(builder.equal(root.get("active"), Boolean.TRUE));
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<Long> where = criteria.select(builder.count(root)).where(builder.and(predicates.toArray(pa)));
        return manager.createQuery(where).getSingleResult();
    }

}
