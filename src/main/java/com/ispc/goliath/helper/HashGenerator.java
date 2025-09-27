/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.helper;

import com.ispc.goliath.data.entity.Ticket;
import java.util.UUID;

/**
 *
 * @author edgar
 */
public class HashGenerator {

    public static String generateTicketHash(Ticket ticket) {
        UUID id = UUID.randomUUID();
        return id.toString();
    }

    public static String generateTicketHash() {
        UUID id = UUID.randomUUID();
        return id.toString();
    }

}
