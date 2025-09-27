/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Ticket;
import com.ispc.goliath.data.filter.TicketFilter;
import com.ispc.goliath.data.filter.TicketMultipleFilter;
import com.ispc.goliath.data.view.TicketMultipleView;
import com.ispc.goliath.data.view.TicketView;
import java.util.Date;
import java.util.List;

/**
 *
 * @author edgar
 */
public interface ExtendendedTicketDAO {

    public List<Ticket> findByPeriod(Date startDate, Date endDate);

    public List<TicketView> findByFilter(TicketFilter tf);

    public List<Ticket> generateDataReport(TicketFilter tf);

    public Long count(TicketFilter filter);

    public List<Ticket> findByFilterByExport(TicketFilter filter);

    public Iterable<TicketMultipleView> findByMultipleFilter(TicketMultipleFilter filter);

    public Long countMultiple(TicketMultipleFilter filter);
}
