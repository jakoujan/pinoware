/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Camera;
import com.ispc.goliath.data.entity.Port;
import org.springframework.data.repository.CrudRepository;

/**
 *
 * @author edgar
 */
public interface CameraDAO extends CrudRepository<Camera, Integer>, ExtendedCameraDAO {

    public Iterable<Camera> findByPort(Port port);

}
