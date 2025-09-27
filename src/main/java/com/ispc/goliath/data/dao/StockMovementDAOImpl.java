/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

public class StockMovementDAOImpl implements ExtendedStockMovementDAO {

    @PersistenceContext
    private EntityManager manager;

}
