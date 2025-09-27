/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.controller;

import com.ispc.goliath.data.dto.StockTransfer;
import com.ispc.goliath.data.entity.Stock;
import com.ispc.goliath.data.filter.CurrentStockFilter;
import com.ispc.goliath.data.filter.StockMovementDetailFilter;
import com.ispc.goliath.data.view.CurrentStock;
import com.ispc.goliath.model.StockModel;
import com.ispc.slibrary.dto.Response;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/stocks")
public class StockController {

    @Autowired
    StockModel stockModel;

    @PostMapping(value = "")
    public Response stocks(@RequestBody CurrentStockFilter filter) {
        return this.stockModel.getStocks(filter);
    }

    @PostMapping(value = "/save")
    public Response save(@RequestBody CurrentStock stock) {
        return this.stockModel.save(stock);
    }

    @PostMapping(value = "/initialize")
    public Response initialize(@RequestBody CurrentStockFilter filter) {
        return this.stockModel.initialize(filter);
    }

    @PostMapping(value = "/initialize/stock")
    public Response initialize(@RequestBody List<CurrentStock> stocks) {
        return this.stockModel.initializeStocks(stocks);
    }

    @PostMapping(value = "/record/movements")
    public Response movements(@RequestBody StockMovementDetailFilter filter) {
        return this.stockModel.movements(filter);
    }

    @GetMapping(value = "/record/movement/evidence")
    public Response movementEvidence(@RequestParam("movementId") Integer movementId) {
        return this.stockModel.movementEvidence(movementId);
    }

    @PostMapping(value = "/export")
    public Response stockExport(@RequestBody CurrentStockFilter filter) {
        return this.stockModel.stockExport(filter);
    }

    @PostMapping(value = "/record/movements/export")
    public Response movementsExport(@RequestBody StockMovementDetailFilter filter) {
        return this.stockModel.movementsExport(filter);
    }

    @GetMapping(value = "/get")
    public Stock get(@RequestParam("productId") Integer productId) {
        return this.stockModel.get(productId);
    }

    @PostMapping(value = "/transfer")
    public Response transfer(@RequestBody StockTransfer transfer) {
        return this.stockModel.transfer(transfer);
    }



}
