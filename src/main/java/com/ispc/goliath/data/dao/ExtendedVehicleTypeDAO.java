/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.VehicleType;
import com.ispc.goliath.data.filter.VehicleTypeFilter;
import java.util.List;

/**
 *
 * @author edgar
 */
public interface ExtendedVehicleTypeDAO {
    
    public List<VehicleType> findByFilter(VehicleTypeFilter filter);
    
}
