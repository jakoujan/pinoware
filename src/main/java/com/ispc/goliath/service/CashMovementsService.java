/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.service;

import com.ispc.goliath.data.entity.CashMovement;
import com.ispc.goliath.data.entity.Ticket;

public interface CashMovementsService {

    public void registerMovement(Ticket ticket);

    public void registerMovement(CashMovement movement);
}
