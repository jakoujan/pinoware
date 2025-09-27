/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Vehicle;
import com.ispc.goliath.data.filter.VehicleFilter;
import java.util.List;

/**
 *
 * @author edgar
 */
public interface ExtendedVehicleDAO {

    public List<Vehicle> findByFilter(VehicleFilter filter);

    public Long count(VehicleFilter filter);

}
