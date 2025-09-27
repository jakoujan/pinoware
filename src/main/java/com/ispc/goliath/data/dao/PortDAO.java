/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Port;
import java.util.List;
import org.springframework.data.repository.CrudRepository;

public interface PortDAO extends CrudRepository<Port, Integer>, ExtendedPortDAO {
    
    @Override
    public List<Port> findAll();

    public Port findByName(String name);

    public List<Port> findByActive(Boolean active);

}
