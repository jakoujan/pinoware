/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.Constants;
import com.ispc.goliath.data.dao.CameraDAO;
import com.ispc.goliath.data.entity.Camera;
import com.ispc.goliath.data.filter.CameraFilter;
import com.ispc.slibrary.dto.Response;
import java.util.List;
import javax.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Transactional
public class CameraModelImpl implements CameraModel {

    private static final Logger LOGGER = LoggerFactory.getLogger(CameraModelImpl.class);
    private static final String SAVE_MESSAGE = "El registro se guardo correctamente";
    private static final String SAVE_EXCEPTION_MESSAGE = "Ocurrio un error al guardar el registro";
    private static final String DELETE_MESSAGE = "El registro se elimino correctamente";
    private static final String DELETE_EXCEPTION_MESSAGE = "Ocurrio un error al eliminar el registro";
    @Autowired
    CameraDAO cameraDAO;

    @Override
    public Response getByFilter(CameraFilter filter) {
        List<Camera> ports = this.cameraDAO.findByFilter(filter);
        Response response = Response.getInstance();
        response.addField(Constants.DATA, ports);
        response.addField(Constants.COUNT, this.cameraDAO.count(filter));
        return response;
    }

    @Override
    public Response save(Camera port) {
        Response response = Response.getInstance();
        try {
            Camera cam = this.cameraDAO.save(port);
            response.setMessage(SAVE_MESSAGE);
            response.setCode(Constants.SAVED_CORRECT);
        } catch (Exception e) {
            LOGGER.error("Error al guardar", e);
            response.setMessage(SAVE_EXCEPTION_MESSAGE);
            response.setCode(Constants.SAVED_EXCEPTION_CORRECT);
            response.setStatus(Response.RESPONSE_NOT_OK);
        }
        return response;
    }

    @Override
    @Transactional
    public Response delete(Camera camera) {
        Response response = Response.getInstance();
        try {
            LOGGER.info("ID:" + camera.getId());
            Camera cam = this.cameraDAO.findById(camera.getId()).get();
            this.cameraDAO.delete(cam);
            response.setMessage(DELETE_MESSAGE);
            response.setCode(Constants.SAVED_CORRECT);
        } catch (Exception e) {
            LOGGER.error("Error al eliminar", e);
            response.setMessage(DELETE_EXCEPTION_MESSAGE);
            response.setCode(Constants.SAVED_EXCEPTION_CORRECT);
            response.setStatus(Response.RESPONSE_NOT_OK);
        }
        return response;
    }
}
