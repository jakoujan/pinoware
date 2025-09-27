/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.data.entity.Camera;
import com.ispc.goliath.data.filter.CameraFilter;
import com.ispc.slibrary.dto.Response;

/**
 *8009119000
 * 5554478080
 * @author edgar
 */
public interface CameraModel {

    public Response getByFilter(CameraFilter filter);

    public Response save(Camera camera);

    public Response delete(Camera camera);
}
