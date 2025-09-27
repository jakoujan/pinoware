package com.ispc.goliath.data.filter;

import com.ispc.goliath.data.view.TicketView;

public class TicketFilter extends Filter<TicketView> {

    private boolean open;

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

}
