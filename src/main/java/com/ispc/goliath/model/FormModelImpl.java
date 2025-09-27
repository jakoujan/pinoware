/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.Constants;
import com.ispc.goliath.data.dao.FormDAO;
import com.ispc.goliath.data.entity.Form;
import com.ispc.goliath.data.filter.FormFilter;
import com.ispc.slibrary.dto.Response;
import java.util.List;
import javax.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Transactional
public class FormModelImpl implements FormModel {

    private static final Logger LOGGER = LoggerFactory.getLogger(FormModelImpl.class);
    private static final String SAVE_MESSAGE = "El registro se guardo correctamente";
    private static final String SAVE_EXCEPTION_MESSAGE = "Ocurrio un error al guardar el registro";
    private static final String DELETE_MESSAGE = "El registro se elimino correctamente";
    private static final String DELETE_EXCEPTION_MESSAGE = "Ocurrio un error al eliminar el registro";
    
    @Autowired
    FormDAO formDAO;

    @Override
    public Response getByFilter(FormFilter filter) {
        List<Form> ports = this.formDAO.findByFilter(filter);
        Response response = Response.getInstance();
        response.addField(Constants.DATA, ports);
        response.addField(Constants.COUNT, this.formDAO.count(filter));
        return response;
    }

    @Override
    public Response save(Form form) {
        Response response = Response.getInstance();
        try {
            form.setActive(Boolean.TRUE);
            this.formDAO.save(form);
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
    public Response delete(Form form) {
        Response response = Response.getInstance();
        try {
            Form pm = this.formDAO.findById(form.getId()).get();
            pm.setActive(Boolean.FALSE);
            this.formDAO.save(pm);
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
