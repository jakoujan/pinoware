/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Hauler;
import com.ispc.goliath.data.filter.HaulerFilter;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

public class HaulerDAOImpl implements ExtendedHaulerDAO {

    @PersistenceContext
    private EntityManager manager;

    @Override
    public List<Hauler> findByFilter(HaulerFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Hauler> criteria = builder.createQuery(Hauler.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<Hauler> root = criteria.from(Hauler.class);
        if (filter.getEntity().getName() != null && !filter.getEntity().getName().isEmpty()) {
            predicates.add(builder.like(builder.upper(root.get("name")), filter.getEntity().getName().toUpperCase().trim() + "%"));
        }
        predicates.add(builder.equal(root.get("editable"), Boolean.TRUE));
        predicates.add(builder.equal(root.get("active"), Boolean.TRUE));
        criteria.orderBy(builder.asc(root.get("id")));
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<Hauler> where = criteria.where(builder.and(predicates.toArray(pa)));
        TypedQuery<Hauler> tq = manager.createQuery(where);
        tq.setFirstResult(filter.getPage() * filter.getRows());
        tq.setMaxResults(filter.getRows());
        return tq.getResultList();
    }

    @Override
    public Long count(HaulerFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Long> criteria = builder.createQuery(Long.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<Hauler> root = criteria.from(Hauler.class);
        if (filter.getEntity().getName() != null && !filter.getEntity().getName().isEmpty()) {
            predicates.add(builder.like(builder.upper(root.get("name")), filter.getEntity().getName().toUpperCase().trim() + "%"));
        }
        predicates.add(builder.equal(root.get("editable"), Boolean.TRUE));
        predicates.add(builder.equal(root.get("active"), Boolean.TRUE));
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<Long> where = criteria.select(builder.count(root)).where(builder.and(predicates.toArray(pa)));
        return manager.createQuery(where).getSingleResult();
    }

}
