/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.filter.CurrentStockFilter;
import com.ispc.goliath.data.view.CurrentStock;

/**
 *
 * @author edgar
 */
interface ExtendedStockDAO {

    public Iterable<CurrentStock> findByFilter(CurrentStockFilter filter);

    public Long count(CurrentStockFilter filter);
}
