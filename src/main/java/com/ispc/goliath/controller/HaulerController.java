/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.controller;

import com.ispc.goliath.data.entity.Hauler;
import com.ispc.goliath.data.filter.HaulerFilter;
import com.ispc.goliath.model.HaulerModel;
import com.ispc.slibrary.dto.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/haulers")
public class HaulerController {

    @Autowired
    HaulerModel haulerModel;

    @PostMapping(value = "")
    public Response list(@RequestBody HaulerFilter filter) {
        return this.haulerModel.getByFilter(filter);
    }

    @PostMapping(value = "/save")
    public Response save(@RequestBody Hauler hauler) {
        return this.haulerModel.save(hauler);
    }

    @PostMapping(value = "/delete")
    public Response delete(@RequestBody Hauler hauler) {
        return this.haulerModel.delete(hauler);
    }

}
