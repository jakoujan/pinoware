/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.Constants;
import com.ispc.goliath.data.dao.CompanyDAO;
import com.ispc.goliath.data.entity.Company;
import com.ispc.goliath.data.filter.CompanyFilter;
import com.ispc.slibrary.dto.Response;
import java.util.List;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Transactional
public class CompanyModelImpl implements CompanyModel {

    private static final String SAVE_MESSAGE = "El registro se guardo correctamente";
    private static final String SAVE_EXCEPTION_MESSAGE = "Ocurrio un error al guardar el registro";
    private static final String DELETE_MESSAGE = "El registro se elimino correctamente";
    private static final String DELETE_EXCEPTION_MESSAGE = "Ocurrio un error al eliminar el registro";
    @Autowired
    CompanyDAO companyDAO;

    @Override
    public Response getByFilter(CompanyFilter filter) {
        List<Company> companys = this.companyDAO.findByFilter(filter);
        Response response = Response.getInstance();
        response.addField(Constants.DATA, companys);
        response.addField(Constants.COUNT, this.companyDAO.count(filter));
        return response;
    }

    @Override
    public Response save(Company company) {
        Response response = Response.getInstance();
        try {
            company.setActive(Boolean.TRUE);
            this.companyDAO.save(company);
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
    public Response delete(Company company) {
        Response response = Response.getInstance();
        try {
            company.setActive(Boolean.FALSE);
            this.companyDAO.save(company);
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
