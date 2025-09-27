/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Camera;
import com.ispc.goliath.data.filter.CameraFilter;
import java.util.List;

/**
 *
 * @author edgar
 */
public interface ExtendedCameraDAO {

    public List<Camera> findByFilter(CameraFilter filter);

    public Long count(CameraFilter filter);
}
