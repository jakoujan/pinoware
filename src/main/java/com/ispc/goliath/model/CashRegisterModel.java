/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.data.dto.CashRegisterDTO;
import com.ispc.goliath.data.entity.CashRegister;
import com.ispc.slibrary.dto.Response;

/**
 *
 * @author edgar
 */
public interface CashRegisterModel {

    public Response save(CashRegister cashRegister);

    public Response closingData(CashRegisterDTO cashRegisterDTO);
}
