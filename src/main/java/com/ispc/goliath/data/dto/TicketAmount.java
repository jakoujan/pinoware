/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dto;

import com.ispc.goliath.data.entity.Ticket;
import java.math.BigDecimal;

/**
 *
 * @author edgar
 */
public class TicketAmount {

    final Ticket ticket;
    final BigDecimal amount;

    public TicketAmount(Ticket ticket, BigDecimal amount) {
        this.ticket = ticket;
        this.amount = amount;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public BigDecimal getAmount() {
        return amount;
    }

}
