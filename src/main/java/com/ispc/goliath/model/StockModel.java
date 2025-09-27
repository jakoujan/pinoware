/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.data.dto.StockTransfer;
import com.ispc.goliath.data.entity.Stock;
import com.ispc.goliath.data.filter.CurrentStockFilter;
import com.ispc.goliath.data.filter.StockMovementDetailFilter;
import com.ispc.goliath.data.view.CurrentStock;
import com.ispc.slibrary.dto.Response;
import java.util.List;

/**
 *
 * @author edgar
 */
public interface StockModel {

    public Response save(CurrentStock stock);

    public Response getStocks(CurrentStockFilter filter);

    public Response initialize(CurrentStockFilter filter);

    public Response initializeStocks(List<CurrentStock> stocks);

    public Response movements(StockMovementDetailFilter filter);

    public Response movementEvidence(Integer movementId);

    public Response stockExport(CurrentStockFilter filter);

    public Response movementsExport(StockMovementDetailFilter filter);

    public Stock get(Integer productId);

    public Response transfer(StockTransfer transfer);

}
