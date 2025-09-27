/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.filter;

import com.ispc.goliath.data.view.CurrentStock;

/**
 *
 * @author edgar
 */
public class CurrentStockFilter extends Filter<CurrentStock> {

    private boolean noStock = false;

    public boolean isNoStock() {
        return noStock;
    }

    public void setNoStock(boolean noStock) {
        this.noStock = noStock;
    }

}
