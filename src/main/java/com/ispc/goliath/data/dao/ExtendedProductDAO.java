/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Product;
import com.ispc.goliath.data.filter.ProductFilter;
import java.util.List;

/**
 *
 * @author edgar
 */
public interface ExtendedProductDAO {

    public List<Product> findByFilter(ProductFilter filter);

    public Long count(ProductFilter filter);

}
