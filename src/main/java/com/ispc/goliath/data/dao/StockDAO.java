/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Product;
import com.ispc.goliath.data.entity.Stock;
import java.util.Optional;
import org.springframework.data.repository.PagingAndSortingRepository;

/**
 *
 * @author edgar
 */
public interface StockDAO extends PagingAndSortingRepository<Stock, Integer>, ExtendedStockDAO {

    public Optional<Stock> findByProduct(Product product);

}
