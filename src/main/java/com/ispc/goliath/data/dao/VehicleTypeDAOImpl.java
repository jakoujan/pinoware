/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.VehicleType;
import com.ispc.goliath.data.filter.VehicleTypeFilter;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

public class VehicleTypeDAOImpl implements ExtendedVehicleTypeDAO {

    @PersistenceContext
    private EntityManager manager;

    @Override
    public List<VehicleType> findByFilter(VehicleTypeFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<VehicleType> criteria = builder.createQuery(VehicleType.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<VehicleType> root = criteria.from(VehicleType.class);
        if (filter.getEntity().getDescription() != null && !filter.getEntity().getDescription().isEmpty()) {
            predicates.add(builder.like(builder.upper(root.get("description")), filter.getEntity().getDescription().trim() + "%"));
        }
        predicates.add(builder.equal(root.get("active"), Boolean.TRUE));
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<VehicleType> where = criteria.where(builder.and(predicates.toArray(pa)));
        TypedQuery<VehicleType> tq = manager.createQuery(where);
        tq.setFirstResult(filter.getPage() * filter.getRows());
        tq.setMaxResults(filter.getRows());
        return tq.getResultList();
    }

}
