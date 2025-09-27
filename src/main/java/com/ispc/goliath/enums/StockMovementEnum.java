/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.enums;

/**
 *
 * @author edgar
 */
public enum StockMovementEnum {
    SALE(1),
    PURCHASE(2),
    ADJUST(3),
    INBOUND_TRANSFER(4),
    OUTBOUND_TRANSFER(5);

    public Integer value;

    private StockMovementEnum(Integer value) {
        this.value = value;
    }
}
