/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.controller;

import com.ispc.goliath.data.entity.CashMovement;
import com.ispc.goliath.data.filter.CashMovementFilter;
import com.ispc.goliath.model.CashMovementModel;
import com.ispc.slibrary.dto.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cash/movement")
public class CashMovementController {

    @Autowired
    CashMovementModel cashMovementModel;

    @PostMapping(value = "")
    public Response list(@RequestBody CashMovementFilter filter) {
        return this.cashMovementModel.getByFilter(filter);
    }
    
    @GetMapping(value = "/get")
    public CashMovement get(@RequestParam("id") Integer id) {
        return this.cashMovementModel.get(id);
    }

    @PostMapping(value = "/save")
    public Response save(@RequestBody CashMovement cashMovement) {
        return this.cashMovementModel.save(cashMovement);
    }

    @PostMapping(value = "/delete")
    public Response delete(@RequestBody CashMovement cashMovement) {
        return this.cashMovementModel.delete(cashMovement);
    }
    
    @PostMapping(value = "/export")
    public Response movementsExport(@RequestBody CashMovementFilter filter) {
        return this.cashMovementModel.movementsExport(filter);
    }

}
