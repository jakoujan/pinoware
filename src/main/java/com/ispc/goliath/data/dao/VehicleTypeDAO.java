/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.VehicleType;
import java.util.List;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface VehicleTypeDAO extends PagingAndSortingRepository<VehicleType, Integer>, ExtendedVehicleTypeDAO {

    public List<VehicleType> findByActive(Boolean active);
    
}
