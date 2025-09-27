package com.ispc.goliath.service;

import com.ispc.goliath.data.entity.StockMovement;
import com.ispc.goliath.data.entity.Ticket;
import com.ispc.goliath.data.view.CurrentStock;
import com.ispc.goliath.enums.StockMovementEnum;

public interface StockService {

    public void alterStock(Ticket ticket);

    public StockMovement alterStock(CurrentStock stock, StockMovementEnum movementEnum);

    public void alterStock(CurrentStock stock);
}
