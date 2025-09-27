/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.data.entity.VehicleType;
import com.ispc.goliath.data.filter.VehicleTypeFilter;
import com.ispc.slibrary.dto.Response;

/**
 *
 * @author edgar
 */
public interface VehicleTypeModel {

    public Response getByFilter(VehicleTypeFilter filter);

    public Response save(VehicleType vehicleType);

    public Response delete(VehicleType vehicleType);
}
