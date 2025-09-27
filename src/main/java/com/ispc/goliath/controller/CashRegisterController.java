/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.controller;

import com.ispc.goliath.data.dto.CashRegisterDTO;
import com.ispc.goliath.data.entity.CashRegister;
import com.ispc.goliath.model.CashRegisterModel;
import com.ispc.slibrary.dto.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cash/register")
public class CashRegisterController {

    @Autowired
    CashRegisterModel cashRegisterModel;

    @PostMapping(value = "/save")
    public Response save(@RequestBody CashRegister cashRegister) {
        return this.cashRegisterModel.save(cashRegister);
    }

    @PostMapping(value = "/closing")
    public Response closingData(@RequestBody CashRegisterDTO cashRegisterDTO) {
        return this.cashRegisterModel.closingData(cashRegisterDTO);
    }

}
