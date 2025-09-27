/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.controller;

import com.ispc.goliath.data.entity.Camera;
import com.ispc.goliath.data.filter.CameraFilter;
import com.ispc.goliath.model.CameraModel;
import com.ispc.slibrary.dto.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cameras")
public class CameraController {

    @Autowired
    CameraModel cameraModel;

    @PostMapping(value = "")
    public Response list(@RequestBody CameraFilter filter) {
        return this.cameraModel.getByFilter(filter);
    }

    @PostMapping(value = "/save")
    public Response save(@RequestBody Camera camera) {
        return this.cameraModel.save(camera);
    }

    @PostMapping(value = "/delete")
    public Response delete(@RequestBody Camera camera) {
        return this.cameraModel.delete(camera);
    }

}
