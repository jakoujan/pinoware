/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Port;
import com.ispc.goliath.data.filter.PortFilter;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

/**
 *
 * @author edgar
 */
public class PortDAOImpl implements ExtendedPortDAO {

    @PersistenceContext
    private EntityManager manager;

    @Override
    public List<Port> findByFilter(PortFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Port> criteria = builder.createQuery(Port.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<Port> root = criteria.from(Port.class);
        if (filter.getEntity().getDescription() != null && !filter.getEntity().getDescription().isEmpty()) {
            predicates.add(builder.like(root.get("description"), "%" + filter.getEntity().getDescription() + "%"));
        }
        predicates.add(builder.equal(root.get("active"), Boolean.TRUE));
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<Port> where = criteria.where(builder.and(predicates.toArray(pa)));
        TypedQuery<Port> tq = manager.createQuery(where);
        return tq.getResultList();
    }

    @Override
    public List<Port> findByUnused() {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Port> criteria = builder.createQuery(Port.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<Port> root = criteria.from(Port.class);
        predicates.add(builder.equal(root.get("active"), Boolean.TRUE));
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<Port> where = criteria.where(builder.and(predicates.toArray(pa)));
        TypedQuery<Port> tq = manager.createQuery(where);
        return tq.getResultList();
    }
}
