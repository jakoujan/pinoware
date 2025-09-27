/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.Constants;
import com.ispc.goliath.data.dao.CashMovementDAO;
import com.ispc.goliath.data.dao.CashRegisterDAO;
import com.ispc.goliath.data.dao.UserDAO;
import com.ispc.goliath.data.dto.CashRegisterDTO;
import com.ispc.goliath.data.entity.CashRegister;
import com.ispc.goliath.data.entity.User;
import com.ispc.goliath.data.filter.CashMovementFilter;
import com.ispc.goliath.data.view.CashMovementView;
import com.ispc.slibrary.dto.Response;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Optional;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
@Transactional
public class CashRegisterModelImpl implements CashRegisterModel {

    private static final String SAVE_MESSAGE = "El registro se guardo correctamente";
    private static final String SAVE_EXCEPTION_MESSAGE = "Ocurrio un error al guardar el registro";

    @Autowired
    CashRegisterDAO cashRegisterDAO;

    @Autowired
    CashMovementDAO cashMovementDAO;

    @Autowired
    UserDAO userDAO;

    @Override
    public Response save(CashRegister cashRegister) {
        Response response = Response.getInstance();
        try {
            if (cashRegister.getId() == null) {
                cashRegister.setMovementDate(new Date());
                cashRegister.setMovementType(1);
                Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
                String username = authentication.getName();
                Optional<User> ou = this.userDAO.findByUsername(username);
                cashRegister.setUser(ou.get());
            }
            this.cashRegisterDAO.save(cashRegister);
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
    public Response closingData(CashRegisterDTO cashRegisterDTO) {
        Response response = Response.getInstance();

        CashMovementFilter filter = new CashMovementFilter();
        filter.setEntity(new CashMovementView());
        filter.getEntity().setUserId(cashRegisterDTO.getUser().getId());
        filter.setStartDate(cashRegisterDTO.getDate());
        filter.setEndDate(cashRegisterDTO.getDate());
        filter.getEntity().setMovementTypeId((short) 2); //SALIDA
        filter.getEntity().setPaymentMethodId(1); //EFECTIVO
        Iterable<CashMovementView> outCashRecords = this.cashMovementDAO.findByFilter(filter);
        BigDecimal outCashAmount = BigDecimal.ZERO;
        outCashAmount.setScale(2);
        for (CashMovementView r : outCashRecords) {
            outCashAmount = outCashAmount.add(r.getAmount());
        }
        response.addField("outCashRecords", outCashRecords);
        response.addField("outCashAmount", outCashAmount);
        filter.getEntity().setMovementTypeId((short) 1); //ENTRADA
        filter.getEntity().setPaymentMethodId(1); //EFECTIVO
        Iterable<CashMovementView> inCashRecords = this.cashMovementDAO.findByFilter(filter);
        BigDecimal inCashAmount = BigDecimal.ZERO;
        inCashAmount.setScale(2);
        for (CashMovementView r : inCashRecords) {
            inCashAmount = inCashAmount.add(r.getAmount());
        }
        response.addField("inCashRecords", inCashRecords);
        response.addField("inCashAmount", inCashAmount);

        Optional<CashRegister> cashRegister = this.cashRegisterDAO.findByUserAndMovementTypeAndMovementDate(cashRegisterDTO.getUser(), 1, cashRegisterDTO.getDate());
        response.addField("cashRegister", cashRegister);

        return response;
    }
}
