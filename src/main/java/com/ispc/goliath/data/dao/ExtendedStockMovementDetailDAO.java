/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.filter.StockMovementDetailFilter;
import com.ispc.goliath.data.view.StockMovementDetail;
import java.util.List;

/**
 *
 * @author edgar
 */
public interface ExtendedStockMovementDetailDAO {

    public List<StockMovementDetail> filter(StockMovementDetailFilter filter);

    public Long count(StockMovementDetailFilter filter);

}
