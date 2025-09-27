/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.service;

import com.ispc.goliath.data.dao.CashRegisterDAO;
import com.ispc.goliath.data.dao.UserDAO;
import com.ispc.goliath.data.entity.User;
import java.util.Date;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class CashRegisterServiceImpl implements CashRegisterService {

    @Autowired
    UserDAO userDAO;

    @Autowired
    CashRegisterDAO cashRegisterDAO;

    @Override
    public boolean checkCashRegisterSession() {
        Date now = new Date();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        Optional<User> ou = this.userDAO.findByUsername(username);
        Long exist = this.cashRegisterDAO.countByUserAndMovementTypeAndMovementDate(ou.get(), 1, now);
        return exist == 1;
    }

}
