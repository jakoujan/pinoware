/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Camera;
import com.ispc.goliath.data.filter.CameraFilter;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

public class CameraDAOImpl implements ExtendedCameraDAO {

    @PersistenceContext
    private EntityManager manager;

    @Override
    public List<Camera> findByFilter(CameraFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Camera> criteria = builder.createQuery(Camera.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<Camera> root = criteria.from(Camera.class);
        if (filter.getEntity().getDescription()!= null && !filter.getEntity().getDescription().isEmpty()) {
            predicates.add(builder.like(builder.upper(root.get("description")), filter.getEntity().getDescription().toUpperCase().trim() + "%"));
        }
        criteria.orderBy(builder.asc(root.get("id")));
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<Camera> where = criteria.where(builder.and(predicates.toArray(pa)));
        TypedQuery<Camera> tq = manager.createQuery(where);
        tq.setFirstResult(filter.getPage() * filter.getRows());
        tq.setMaxResults(filter.getRows());
        return tq.getResultList();
    }

    @Override
    public Long count(CameraFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Long> criteria = builder.createQuery(Long.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<Camera> root = criteria.from(Camera.class);
        if (filter.getEntity().getDescription()!= null && !filter.getEntity().getDescription().isEmpty()) {
            predicates.add(builder.like(builder.upper(root.get("description")), filter.getEntity().getDescription().toUpperCase().trim() + "%"));
        }
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<Long> where = criteria.select(builder.count(root)).where(builder.and(predicates.toArray(pa)));
        return manager.createQuery(where).getSingleResult();
    }

}
