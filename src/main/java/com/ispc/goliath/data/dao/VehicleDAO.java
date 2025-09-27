/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Vehicle;
import com.ispc.goliath.data.filter.VehicleFilter;
import java.util.List;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface VehicleDAO extends PagingAndSortingRepository<Vehicle, Integer>, ExtendedVehicleDAO {

    public List<Vehicle> findByActive(Boolean active);

}
