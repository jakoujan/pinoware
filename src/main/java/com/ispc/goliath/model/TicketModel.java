/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.data.entity.Ticket;
import com.ispc.goliath.data.filter.TicketFilter;
import com.ispc.goliath.data.filter.TicketMultipleFilter;
import com.ispc.slibrary.dto.Response;

/**
 *
 * @author edgar
 */
public interface TicketModel {

    public Response getByFilter(TicketFilter filter);

    public Response save(Ticket ticket);

    public Response delete(Ticket ticket);

    public Response getTicket(Integer id);

    public Response reprint(Integer ticketId);

    public Response export(TicketFilter filter);

    public Response getByFilterMultiple(TicketMultipleFilter filter);

    public Response imagesFromCameras(Integer portId);

    public Response multipleExport(TicketFilter filter);

    public String mock(Ticket ticket);

    public Response report(TicketFilter filter);

}
