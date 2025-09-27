/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.filter;

import com.ispc.goliath.data.view.TicketMultipleView;

/**
 *
 * @author edgar
 */
public class TicketMultipleFilter extends Filter<TicketMultipleView> {

    private boolean open;

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }
}
