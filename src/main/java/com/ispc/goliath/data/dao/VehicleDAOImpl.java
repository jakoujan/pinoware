/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Vehicle;
import com.ispc.goliath.data.filter.VehicleFilter;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

public class VehicleDAOImpl implements ExtendedVehicleDAO {

    @PersistenceContext
    private EntityManager manager;

    @Override
    public List<Vehicle> findByFilter(VehicleFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Vehicle> criteria = builder.createQuery(Vehicle.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<Vehicle> root = criteria.from(Vehicle.class);
        if (filter.getEntity().getDescription() != null && !filter.getEntity().getDescription().isEmpty()) {
            predicates.add(builder.like(builder.upper(root.get("description")), filter.getEntity().getDescription().trim() + "%"));
        }

        if (filter.getEntity().getPlates() != null && !filter.getEntity().getPlates().isEmpty()) {
            predicates.add(builder.like(builder.upper(root.get("plates")), filter.getEntity().getPlates().trim() + "%"));
        }
        predicates.add(builder.equal(root.get("active"), Boolean.TRUE));
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<Vehicle> where = criteria.where(builder.and(predicates.toArray(pa)));
        TypedQuery<Vehicle> tq = manager.createQuery(where);
        tq.setFirstResult(filter.getPage() * filter.getRows());
        tq.setMaxResults(filter.getRows());
        return tq.getResultList();
    }

    @Override
    public Long count(VehicleFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Long> criteria = builder.createQuery(Long.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<Vehicle> root = criteria.from(Vehicle.class);
        if (filter.getEntity().getDescription() != null && !filter.getEntity().getDescription().isEmpty()) {
            predicates.add(builder.like(builder.upper(root.get("description")), filter.getEntity().getDescription().trim() + "%"));
        }

        if (filter.getEntity().getPlates() != null && !filter.getEntity().getPlates().isEmpty()) {
            predicates.add(builder.like(builder.upper(root.get("plates")), filter.getEntity().getPlates().trim() + "%"));
        }
        predicates.add(builder.equal(root.get("active"), Boolean.TRUE));
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<Long> where = criteria.select(builder.count(root)).where(builder.and(predicates.toArray(pa)));
        return manager.createQuery(where).getSingleResult();
    }

}
