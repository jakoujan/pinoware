/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.controller;

import com.ispc.goliath.data.entity.VehicleType;
import com.ispc.goliath.data.filter.VehicleTypeFilter;
import com.ispc.goliath.model.VehicleTypeModel;
import com.ispc.slibrary.dto.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/vehicles/types")
public class VehicleTypeController {

    @Autowired
    VehicleTypeModel vehicleModel;

    @PostMapping(value = "")
    public Response list(@RequestBody VehicleTypeFilter filter) {
        return this.vehicleModel.getByFilter(filter);
    }

    @PostMapping(value = "/save")
    public Response save(@RequestBody VehicleType vehicle) {
        return this.vehicleModel.save(vehicle);
    }

    @PostMapping(value = "/delete")
    public Response delete(@RequestBody VehicleType vehicle) {
        return this.vehicleModel.delete(vehicle);
    }

}
