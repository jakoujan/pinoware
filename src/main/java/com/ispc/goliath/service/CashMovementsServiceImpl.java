/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.service;

import com.ispc.goliath.Constants;
import com.ispc.goliath.data.dao.CashMovementDAO;
import com.ispc.goliath.data.dao.PaymentMethodDAO;
import com.ispc.goliath.data.dao.UserDAO;
import com.ispc.goliath.data.entity.CashMovement;
import com.ispc.goliath.data.entity.CashMovementType;
import com.ispc.goliath.data.entity.Ticket;
import com.ispc.goliath.data.entity.User;
import java.util.Date;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CashMovementsServiceImpl implements CashMovementsService {

    @Autowired
    UserDAO userDAO;
    @Autowired
    CashMovementDAO cashMovementDAO;
    @Autowired
    PaymentMethodDAO paymentMethodDAO;

    @Override
    @Transactional(propagation = Propagation.SUPPORTS)
    public void registerMovement(Ticket ticket) {
        Date now = new Date();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        Optional<User> ou = this.userDAO.findByUsername(username);

        if (ticket.isPublicScale()) {
            CashMovement movement = new CashMovement();
            movement.setAmount(ticket.getVehicleType().getPrice());
            movement.setConcept("Pesaje en bascula publica");
            movement.setPaymentMethod(this.paymentMethodDAO.findById(Constants.PAYMENT_METHOD_CASH).get());
            movement.setMovementType(new CashMovementType((short) Constants.SALE));
            this.registerMovement(movement);
        } else {
            ticket.getPayments().forEach((payment) -> {
                CashMovement movement = new CashMovement();
                movement.setActive(Boolean.TRUE);
                movement.setAmount(payment.getAmount());
                movement.setMovementDate(now);
                movement.setPaymentMethod(payment.getPaymentMethod());
                movement.setUser(ou.get());
                if (ticket.getTransaction() == Constants.SALE) {
                    if (ticket.getProducts().isEmpty()) {
                        movement.setConcept("Venta, " + ticket.getProduct().getShortDescription());
                    } else {
                        movement.setConcept("Venta productos varios");
                    }
                    movement.setMovementType(new CashMovementType((short) Constants.SALE));
                } else {
                    if (ticket.getProducts().isEmpty()) {
                        movement.setConcept("Compra, " + ticket.getProduct().getShortDescription());
                    } else {
                        movement.setConcept("Compra productos varios");
                    }
                    movement.setMovementType(new CashMovementType((short) Constants.PURCHASE));
                }
                this.cashMovementDAO.save(movement);
            });
        }

    }

    @Override
    @Transactional(propagation = Propagation.SUPPORTS)
    public void registerMovement(CashMovement movement) {
        Date now = new Date();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        Optional<User> ou = this.userDAO.findByUsername(username);
        movement.setActive(Boolean.TRUE);
        movement.setMovementDate(now);
        movement.setUser(ou.get());
        this.cashMovementDAO.save(movement);
    }

}
