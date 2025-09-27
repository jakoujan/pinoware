/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dto;

import com.ispc.goliath.data.entity.Port;
import java.math.BigDecimal;

/**
 *
 * @author edgar
 */
public class StockTransfer {

    private Integer toProduct;
    private Integer fromProduct;
    private BigDecimal quantity;
    private Port port;

    public StockTransfer() {
    }

    public StockTransfer(Integer toProduct, Integer fromProduct, BigDecimal quantity) {
        this.toProduct = toProduct;
        this.fromProduct = fromProduct;
        this.quantity = quantity;
    }

    public Integer getToProduct() {
        return toProduct;
    }

    public void setToProduct(Integer toProduct) {
        this.toProduct = toProduct;
    }

    public Integer getFromProduct() {
        return fromProduct;
    }

    public void setFromProduct(Integer fromProduct) {
        this.fromProduct = fromProduct;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public Port getPort() {
        return port;
    }

    public void setPort(Port port) {
        this.port = port;
    }

}
