/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.Constants;
import com.ispc.goliath.data.dao.VehicleDAO;
import com.ispc.goliath.data.entity.Vehicle;
import com.ispc.goliath.data.filter.VehicleFilter;
import com.ispc.slibrary.dto.Response;
import java.util.List;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Transactional
public class VehicleModelImpl implements VehicleModel {

    private static final String SAVE_MESSAGE = "El registro se guardo correctamente";
    private static final String SAVE_EXCEPTION_MESSAGE = "Ocurrio un error al guardar el registro";
    private static final String DELETE_MESSAGE = "El registro se elimino correctamente";
    private static final String DELETE_EXCEPTION_MESSAGE = "Ocurrio un error al eliminar el registro";
    @Autowired
    VehicleDAO vehicleDAO;

    @Override
    public Response getByFilter(VehicleFilter filter) {
        List<Vehicle> vehicles = this.vehicleDAO.findByFilter(filter);
        Response response = Response.getInstance();
        response.addField(Constants.DATA, vehicles);
        response.addField(Constants.COUNT, this.vehicleDAO.count(filter));
        return response;
    }

    @Override
    public Response save(Vehicle vehicle) {
        Response response = Response.getInstance();
        try {
            vehicle.setActive(Boolean.TRUE);
            this.vehicleDAO.save(vehicle);
            response.setMessage(SAVE_MESSAGE);
            response.setCode(Constants.SAVED_CORRECT);
        } catch (Exception e) {
            response.setMessage(SAVE_EXCEPTION_MESSAGE);
            response.setCode(Constants.SAVED_EXCEPTION_CORRECT);
            response.setStatus(Response.RESPONSE_NOT_OK);
        }
        return response;
    }

    @Override
    public Response delete(Vehicle port) {
        Response response = Response.getInstance();
        try {
            port.setActive(Boolean.FALSE);
            Vehicle us = this.vehicleDAO.save(port);
            response.setMessage(DELETE_MESSAGE);
            response.setCode(Constants.SAVED_CORRECT);
        } catch (Exception e) {
            response.setMessage(DELETE_EXCEPTION_MESSAGE);
            response.setCode(Constants.SAVED_EXCEPTION_CORRECT);
            response.setStatus(Response.RESPONSE_NOT_OK);
        }
        return response;
    }
}
