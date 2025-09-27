package com.ispc.goliath.controller;

import com.ispc.goliath.data.entity.Ticket;
import com.ispc.goliath.data.filter.TicketFilter;
import com.ispc.goliath.data.filter.TicketMultipleFilter;
import com.ispc.goliath.model.TicketModel;
import com.ispc.slibrary.dto.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    @Autowired
    TicketModel ticketModel;

    @PostMapping(value = "")
    public Response list(@RequestBody TicketFilter filter) {
        return this.ticketModel.getByFilter(filter);
    }

    @GetMapping(value = "/ticket")
    public Response ticket(@RequestParam("ticketId") Integer ticketId) {
        return this.ticketModel.getTicket(ticketId);
    }

    @PostMapping(value = "/save")
    public Response save(@RequestBody Ticket ticket) {
        return this.ticketModel.save(ticket);
    }

    @PostMapping(value = "/delete")
    public Response delete(@RequestBody Ticket ticket) {
        return this.ticketModel.delete(ticket);
    }

    @GetMapping(value = "/reprint")
    public Response reprint(@RequestParam("ticketId") Integer ticketId) {
        return this.ticketModel.reprint(ticketId);
    }

    @PostMapping(value = "/export")
    public Response export(@RequestBody TicketFilter filter) {
        return this.ticketModel.export(filter);
    }

    @PostMapping(value = "/report")
    public Response report(@RequestBody TicketFilter filter) {
        return this.ticketModel.report(filter);
    }

    @PostMapping(value = "/multiple")
    public Response list(@RequestBody TicketMultipleFilter filter) {
        return this.ticketModel.getByFilterMultiple(filter);
    }

    @PostMapping(value = "/multiple/export")
    public Response multipleExport(@RequestBody TicketFilter filter) {
        return this.ticketModel.multipleExport(filter);
    }

    @GetMapping(value = "/cameras/images")
    public Response imagesFromCameras(@RequestParam("portId") Integer portId) {
        return this.ticketModel.imagesFromCameras(portId);
    }

    @PostMapping(value = "/mock")
    public String mock(@RequestBody Ticket ticket) {
        return this.ticketModel.mock(ticket);
    }

}
