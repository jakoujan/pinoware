/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Hauler;
import java.util.List;
import org.springframework.data.repository.CrudRepository;

/**
 *
 * @author edgar
 */
public interface HaulerDAO extends CrudRepository<Hauler, Integer>, ExtendedHaulerDAO {

    @Override
    public List<Hauler> findAll();

    public List<Hauler> findByActive(Boolean active);

}
