/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Status;
import com.ispc.goliath.data.entity.Ticket;
import com.ispc.goliath.data.filter.TicketFilter;
import com.ispc.goliath.data.filter.TicketMultipleFilter;
import com.ispc.goliath.data.view.TicketMultipleView;
import com.ispc.goliath.data.view.TicketView;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Path;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

public class TicketDAOImpl implements ExtendendedTicketDAO {

    @PersistenceContext
    private EntityManager manager;

    @Override
    public List<Ticket> findByPeriod(Date startDate, Date endDate) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Ticket> criteria = builder.createQuery(Ticket.class);
        Root<Ticket> root = criteria.from(Ticket.class);
        Path<Date> dateEntryPath = root.get("date");
        root.fetch("company");
        root.fetch("ticket");
        root.fetch("user");
        root.fetch("hauler");
        CriteriaQuery<Ticket> where = criteria.where(builder.between(dateEntryPath, startDate, endDate));
        TypedQuery<Ticket> createQuery = this.manager.createQuery(where);
        return createQuery.getResultList();
    }

    @Override
    public List<TicketView> findByFilter(TicketFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<TicketView> criteria = builder.createQuery(TicketView.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<TicketView> root = criteria.from(TicketView.class);
        if (filter.getEntity().getTicketId() != 0) {
            predicates.add(builder.equal(root.get("ticketId"), filter.getEntity().getTicketId()));
        }
        if (filter.getEntity().getType()!= 0) {
            predicates.add(builder.equal(root.get("type"), filter.getEntity().getType()));
        }
        if (filter.getEntity().getCompanyId() != 0) {
            predicates.add(builder.equal(root.get("companyId"), filter.getEntity().getCompanyId()));
        }
        if (filter.getEntity().getTruckId() != null && !filter.getEntity().getTruckId().isEmpty()) {
            predicates.add(builder.like(root.get("truckId"), "%" + filter.getEntity().getTruckId() + "%"));
        }
        if (filter.getStartDate() != null && filter.getEndDate() != null) {
            predicates.add(builder.between(root.<Date>get("ticketDate"), filter.getStartDate(), filter.getEndDate()));
        }
        if (filter.isOpen()) {
            predicates.add(builder.notEqual(root.get("status"), Status.FINISH));
        }
        criteria.orderBy(builder.desc(root.get("ticketId")));
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<TicketView> where = criteria.where(builder.and(predicates.toArray(pa)));
        TypedQuery<TicketView> tq = manager.createQuery(where);
        tq.setFirstResult(filter.getPage() * filter.getRows());
        tq.setMaxResults(filter.getRows());
        return tq.getResultList();
    }

    @Override
    public List<Ticket> generateDataReport(TicketFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Ticket> criteria = builder.createQuery(Ticket.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<Ticket> root = criteria.from(Ticket.class);
        root.fetch("company");
        root.fetch("ticket");
        root.fetch("user");
        root.fetch("hauler");
        if (filter.getEntity().getTicketId() != 0) {
            predicates.add(builder.equal(root.get("ticketId"), filter.getEntity().getTicketId()));
        }
        if (filter.getEntity().getCompanyId() != 0) {
            predicates.add(builder.equal(root.get("companyId"), filter.getEntity().getCompanyId()));
        }
        if (filter.getEntity().getTruckId() != null && !filter.getEntity().getTruckId().isEmpty()) {
            predicates.add(builder.like(root.get("truckId"), "%" + filter.getEntity().getTruckId() + "%"));
        }

        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<Ticket> where = criteria.where(builder.and(predicates.toArray(pa)));
        TypedQuery<Ticket> tq = manager.createQuery(where);
        return tq.getResultList();
    }

    @Override
    public Long count(TicketFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Long> criteria = builder.createQuery(Long.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<TicketView> root = criteria.from(TicketView.class);
        if (filter.getEntity().getTicketId() != 0) {
            predicates.add(builder.equal(root.get("ticketId"), filter.getEntity().getTicketId()));
        }
        if (filter.getEntity().getType() != 0) {
            predicates.add(builder.equal(root.get("type"), filter.getEntity().getType()));
        }
        if (filter.getEntity().getCompanyId() != 0) {
            predicates.add(builder.equal(root.get("companyId"), filter.getEntity().getCompanyId()));
        }
        if (filter.getEntity().getTruckId() != null && !filter.getEntity().getTruckId().isEmpty()) {
            predicates.add(builder.like(root.get("truckId"), "%" + filter.getEntity().getTruckId() + "%"));
        }
        if (filter.getStartDate() != null && filter.getEndDate() != null) {
            predicates.add(builder.between(root.<Date>get("ticketDate"), filter.getStartDate(), filter.getEndDate()));
        }
        if (filter.isOpen()) {
            predicates.add(builder.notEqual(root.get("status"), Status.FINISH));
        }
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<Long> where = criteria.select(builder.count(root)).where(builder.and(predicates.toArray(pa)));
        return manager.createQuery(where).getSingleResult();
    }

    @Override
    public List<Ticket> findByFilterByExport(TicketFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Ticket> criteria = builder.createQuery(Ticket.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<Ticket> root = criteria.from(Ticket.class);
        if (filter.getEntity().getTicketId() != 0) {
            predicates.add(builder.equal(root.get("id"), filter.getEntity().getTicketId()));
        }
        if (filter.getEntity().getType()!= 0) {
            predicates.add(builder.equal(root.get("type"), filter.getEntity().getType()));
        }
        if (filter.getEntity().getCompanyId() != 0) {
            predicates.add(builder.equal(root.get("company"), filter.getEntity().getCompanyId()));
        }
        if (filter.getEntity().getTruckId() != null && !filter.getEntity().getTruckId().isEmpty()) {
            predicates.add(builder.like(root.get("truckId"), "%" + filter.getEntity().getTruckId() + "%"));
        }
        if (filter.getStartDate() != null && filter.getEndDate() != null) {
            predicates.add(builder.between(root.<Date>get("date"), filter.getStartDate(), filter.getEndDate()));
        }
        if (filter.isOpen()) {
            predicates.add(builder.notEqual(root.get("status"), Status.FINISH));
        }
        criteria.orderBy(builder.desc(root.get("id")));
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<Ticket> where = criteria.where(builder.and(predicates.toArray(pa)));
        TypedQuery<Ticket> tq = manager.createQuery(where);
        return tq.getResultList();
    }

    @Override
    public Iterable<TicketMultipleView> findByMultipleFilter(TicketMultipleFilter filter) {
        CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<TicketMultipleView> criteria = builder.createQuery(TicketMultipleView.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<TicketMultipleView> root = criteria.from(TicketMultipleView.class);
        if (filter.getEntity().getTicketId() != 0) {
            predicates.add(builder.equal(root.get("ticketId"), filter.getEntity().getTicketId()));
        }
        if (filter.getEntity().getType()!= 0) {
            predicates.add(builder.equal(root.get("type"), filter.getEntity().getType()));
        }
        if (filter.getEntity().getCompanyId() != 0) {
            predicates.add(builder.equal(root.get("companyId"), filter.getEntity().getCompanyId()));
        }
        if (filter.getEntity().getTruckId() != null && !filter.getEntity().getTruckId().isEmpty()) {
            predicates.add(builder.like(root.get("truckId"), "%" + filter.getEntity().getTruckId() + "%"));
        }
        if (filter.getStartDate() != null && filter.getEndDate() != null) {
            predicates.add(builder.between(root.<Date>get("ticketDate"), filter.getStartDate(), filter.getEndDate()));
        }
        if (filter.isOpen()) {
            predicates.add(builder.notEqual(root.get("status"), Status.FINISH));
        }
        criteria.orderBy(builder.desc(root.get("ticketId")));
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<TicketMultipleView> where = criteria.where(builder.and(predicates.toArray(pa)));
        TypedQuery<TicketMultipleView> tq = manager.createQuery(where);
        tq.setFirstResult(filter.getPage() * filter.getRows());
        tq.setMaxResults(filter.getRows());
        return tq.getResultList();
    }

    @Override
    public Long countMultiple(TicketMultipleFilter filter) {
         CriteriaBuilder builder = this.manager.getCriteriaBuilder();
        CriteriaQuery<Long> criteria = builder.createQuery(Long.class);
        List<Predicate> predicates = new ArrayList<>();
        Root<TicketMultipleView> root = criteria.from(TicketMultipleView.class);
        if (filter.getEntity().getTicketId() != 0) {
            predicates.add(builder.equal(root.get("ticketId"), filter.getEntity().getTicketId()));
        }
        if (filter.getEntity().getCompanyId() != 0) {
            predicates.add(builder.equal(root.get("companyId"), filter.getEntity().getCompanyId()));
        }
        if (filter.getEntity().getTruckId() != null && !filter.getEntity().getTruckId().isEmpty()) {
            predicates.add(builder.like(root.get("truckId"), "%" + filter.getEntity().getTruckId() + "%"));
        }
        if (filter.getStartDate() != null && filter.getEndDate() != null) {
            predicates.add(builder.between(root.<Date>get("ticketDate"), filter.getStartDate(), filter.getEndDate()));
        }
        Predicate[] pa = new Predicate[predicates.size()];
        CriteriaQuery<Long> where = criteria.select(builder.count(root)).where(builder.and(predicates.toArray(pa)));
        return manager.createQuery(where).getSingleResult();
    }
}
