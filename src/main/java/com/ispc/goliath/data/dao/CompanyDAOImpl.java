/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Company;
import com.ispc.goliath.data.filter.CompanyFilter;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

public class CompanyDAOImpl implements ExtendedCompanyDAO {

    @PersistenceContext
    private EntityManager manager;

    @Override
    public List<Company> findByFilter(CompanyFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Company> criteria = builder.createQuery(Company.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<Company> root = criteria.from(Company.class);
        root.fetch("category");
        if (filter.getEntity().getName() != null && !filter.getEntity().getName().isEmpty()) {
            predicates.add(builder.like(builder.upper(root.get("name")), filter.getEntity().getName().toUpperCase().trim() + "%"));
        }
        if (filter.getEntity().getTaxId() != null && !filter.getEntity().getTaxId().isEmpty()) {
            predicates.add(builder.like(builder.upper(root.get("taxId")), filter.getEntity().getTaxId().toUpperCase().trim() + "%"));
        }
        if (filter.getEntity().getContact() != null && !filter.getEntity().getContact().isEmpty()) {
            predicates.add(builder.like(builder.upper(root.get("operator")), filter.getEntity().getContact().toUpperCase().trim() + "%"));
        }

        if (filter.getEntity().getCategory() != null) {
            predicates.add(builder.equal(root.get("category"), filter.getEntity().getCategory()));
        }
        criteria.orderBy(builder.asc(root.get("name")));
        predicates.add(builder.equal(root.get("active"), Boolean.TRUE));
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<Company> where = criteria.where(builder.and(predicates.toArray(pa)));
        TypedQuery<Company> tq = manager.createQuery(where);
        tq.setFirstResult(filter.getPage() * filter.getRows());
        tq.setMaxResults(filter.getRows());
        return tq.getResultList();
    }

    @Override
    public Long count(CompanyFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Long> criteria = builder.createQuery(Long.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<Company> root = criteria.from(Company.class);
        if (filter.getEntity().getName() != null && !filter.getEntity().getName().isEmpty()) {
            predicates.add(builder.like(builder.upper(root.get("name")), filter.getEntity().getName().toUpperCase().trim() + "%"));
        }
        if (filter.getEntity().getTaxId() != null && !filter.getEntity().getTaxId().isEmpty()) {
            predicates.add(builder.like(builder.upper(root.get("taxId")), filter.getEntity().getTaxId().toUpperCase().trim() + "%"));
        }
        if (filter.getEntity().getContact() != null && !filter.getEntity().getContact().isEmpty()) {
            predicates.add(builder.like(builder.upper(root.get("operator")), filter.getEntity().getContact().toUpperCase().trim() + "%"));
        }

        if (filter.getEntity().getCategory() != null) {
            predicates.add(builder.equal(root.get("category"), filter.getEntity().getCategory()));
        }
        predicates.add(builder.equal(root.get("active"), Boolean.TRUE));
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<Long> where = criteria.select(builder.count(root)).where(builder.and(predicates.toArray(pa)));
        return manager.createQuery(where).getSingleResult();
    }

}
