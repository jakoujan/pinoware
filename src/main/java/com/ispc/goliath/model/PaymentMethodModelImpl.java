/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.Constants;
import com.ispc.goliath.data.dao.PaymentMethodDAO;
import com.ispc.goliath.data.entity.PaymentMethod;
import com.ispc.goliath.data.filter.PaymentMethodFilter;
import com.ispc.slibrary.dto.Response;
import java.util.List;
import javax.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Transactional
public class PaymentMethodModelImpl implements PaymentMethodModel {

    private static final Logger LOGGER = LoggerFactory.getLogger(PaymentMethodModelImpl.class);
    private static final String SAVE_MESSAGE = "El registro se guardo correctamente";
    private static final String SAVE_EXCEPTION_MESSAGE = "Ocurrio un error al guardar el registro";
    private static final String DELETE_MESSAGE = "El registro se elimino correctamente";
    private static final String DELETE_EXCEPTION_MESSAGE = "Ocurrio un error al eliminar el registro";
    @Autowired
    PaymentMethodDAO paymentMethodDAO;

    @Override
    public Response getByFilter(PaymentMethodFilter filter) {
        List<PaymentMethod> ports = this.paymentMethodDAO.findByFilter(filter);
        Response response = Response.getInstance();
        response.addField(Constants.DATA, ports);
        response.addField(Constants.COUNT, this.paymentMethodDAO.count(filter));
        return response;
    }

    @Override
    public Response save(PaymentMethod paymentMethod) {
        Response response = Response.getInstance();
        try {
            paymentMethod.setActive(Boolean.TRUE);
            this.paymentMethodDAO.save(paymentMethod);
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
    public Response delete(PaymentMethod paymentMethod) {
        Response response = Response.getInstance();
        try {
            PaymentMethod pm = this.paymentMethodDAO.findById(paymentMethod.getId()).get();
            pm.setActive(Boolean.FALSE);
            this.paymentMethodDAO.save(pm);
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
