/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.data.entity.CashMovement;
import com.ispc.goliath.data.filter.CashMovementFilter;
import com.ispc.slibrary.dto.Response;

/**
 *
 * @author edgar
 */
public interface CashMovementModel {

    public Response getByFilter(CashMovementFilter filter);

    public Response save(CashMovement cashMovement);

    public Response delete(CashMovement cashMovement);

    public CashMovement get(Integer id);

    public Response movementsExport(CashMovementFilter filter);
}
