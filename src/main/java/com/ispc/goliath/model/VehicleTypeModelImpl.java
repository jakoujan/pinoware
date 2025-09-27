/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.Constants;
import com.ispc.goliath.data.dao.VehicleTypeDAO;
import com.ispc.goliath.data.entity.VehicleType;
import com.ispc.goliath.data.filter.VehicleTypeFilter;
import com.ispc.slibrary.dto.Response;
import java.util.List;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Transactional
public class VehicleTypeModelImpl implements VehicleTypeModel {

    private static final String SAVE_MESSAGE = "El registro se guardo correctamente";
    private static final String SAVE_EXCEPTION_MESSAGE = "Ocurrio un error al guardar el registro";
    private static final String DELETE_MESSAGE = "El registro se elimino correctamente";
    private static final String DELETE_EXCEPTION_MESSAGE = "Ocurrio un error al eliminar el registro";
    @Autowired
    VehicleTypeDAO vehicleTypeDAO;

    @Override
    public Response getByFilter(VehicleTypeFilter filter) {
        List<VehicleType> vehicleTypes = this.vehicleTypeDAO.findByFilter(filter);
        Response response = Response.getInstance();
        response.addField(Constants.DATA, vehicleTypes);
        return response;
    }

    @Override
    public Response save(VehicleType vehicleType) {
        Response response = Response.getInstance();
        try {
            vehicleType.setActive(Boolean.TRUE);
            VehicleType us = this.vehicleTypeDAO.save(vehicleType);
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
    public Response delete(VehicleType vehicleType) {
        Response response = Response.getInstance();
        try {
            vehicleType.setActive(Boolean.FALSE);
            VehicleType us = this.vehicleTypeDAO.save(vehicleType);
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
