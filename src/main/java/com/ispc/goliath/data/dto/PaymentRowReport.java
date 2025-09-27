/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dto;

import com.ispc.goliath.data.entity.Ticket;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author edgar
 */
public class PaymentRowReport {

    private BigDecimal amount = BigDecimal.ZERO;
    private List<TicketAmount> tickets = new ArrayList<>();

    public PaymentRowReport() {

    }

    public BigDecimal getAmount() {
        return amount;
    }

    public List<TicketAmount> getTickets() {
        return tickets;
    }

    public void add(Ticket ticket, BigDecimal amount) {
        this.tickets.add(new TicketAmount(ticket, amount));
        this.amount = this.amount.add(amount);
    }

}
