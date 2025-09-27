/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dto;

import com.ispc.goliath.data.entity.User;
import java.util.Date;

/**
 *
 * @author edgar
 */
public class CashRegisterDTO {

    public User user;
    public Date date;

    public CashRegisterDTO() {
    }

    public CashRegisterDTO(User user, Date date) {
        this.user = user;
        this.date = date;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

}
