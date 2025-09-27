/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.filter.CashMovementFilter;
import com.ispc.goliath.data.view.CashMovementView;

/**
 *
 * @author edgar
 */
public interface ExtendedCashMovementDAO {

    public Iterable<CashMovementView> findByFilter(CashMovementFilter filter);

    public Long count(CashMovementFilter filter);
}
