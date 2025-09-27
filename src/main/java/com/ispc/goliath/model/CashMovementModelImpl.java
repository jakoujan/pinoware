/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.Constants;
import com.ispc.goliath.data.dao.CashMovementDAO;
import com.ispc.goliath.data.entity.CashMovement;
import com.ispc.goliath.data.filter.CashMovementFilter;
import com.ispc.goliath.data.view.CashMovementView;
import com.ispc.goliath.exporter.ExcelFileExporter;
import com.ispc.goliath.service.CashMovementsService;
import com.ispc.slibrary.dto.Response;
import java.io.IOException;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Transactional
public class CashMovementModelImpl implements CashMovementModel {

    private static final String SAVE_MESSAGE = "El registro se guardo correctamente";
    private static final String SAVE_EXCEPTION_MESSAGE = "Ocurrio un error al guardar el registro";
    private static final String DELETE_MESSAGE = "El registro se elimino correctamente";
    private static final String DELETE_EXCEPTION_MESSAGE = "Ocurrio un error al eliminar el registro";

    @Autowired
    CashMovementDAO cashMovementDAO;

    @Autowired
    CashMovementsService cashMovementsService;

    @Override
    public Response getByFilter(CashMovementFilter filter) {
        Iterable<CashMovementView> cashMovements = this.cashMovementDAO.findByFilter(filter);
        Response response = Response.getInstance();
        response.addField(Constants.DATA, cashMovements);
        response.addField(Constants.COUNT, this.cashMovementDAO.count(filter));
        return response;
    }

    @Override
    public Response save(CashMovement cashMovement) {
        Response response = Response.getInstance();
        try {
            this.cashMovementsService.registerMovement(cashMovement);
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
    public Response delete(CashMovement cashMovement) {
        Response response = Response.getInstance();
        try {
            this.cashMovementDAO.save(cashMovement);
            response.setMessage(DELETE_MESSAGE);
            response.setCode(Constants.SAVED_CORRECT);
        } catch (Exception e) {
            response.setMessage(DELETE_EXCEPTION_MESSAGE);
            response.setCode(Constants.SAVED_EXCEPTION_CORRECT);
            response.setStatus(Response.RESPONSE_NOT_OK);
        }
        return response;
    }

    @Override
    public CashMovement get(Integer id) {
        return this.cashMovementDAO.findById(id).get();
    }

    @Override
    public Response movementsExport(CashMovementFilter filter) {
        Response response = Response.getInstance();
        try {
            response.addField(Constants.FILE, ExcelFileExporter.exportCashMovementsB64File(this.cashMovementDAO.findByFilter(filter), filter));
            return response;
        } catch (IOException ex) {
            response.setStatus(Response.RESPONSE_NOT_OK);
            response.setMessage("Ocurrio un error al generar el archivo: " + ex.getMessage());
        }

        return response;
    }
}
