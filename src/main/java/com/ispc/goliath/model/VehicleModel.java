/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.data.entity.Vehicle;
import com.ispc.goliath.data.filter.VehicleFilter;
import com.ispc.slibrary.dto.Response;

/**
 *
 * @author edgar
 */
public interface VehicleModel {

    public Response getByFilter(VehicleFilter filter);

    public Response save(Vehicle vehicle);

    public Response delete(Vehicle vehicle);
}
