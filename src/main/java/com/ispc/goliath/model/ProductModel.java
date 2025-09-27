/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.data.entity.Product;
import com.ispc.goliath.data.filter.ProductFilter;
import com.ispc.slibrary.dto.Response;

/**
 *
 * @author edgar
 */
public interface ProductModel {

    public Response getByFilter(ProductFilter filter);

    public Response save(Product product);

    public Response delete(Product product);
}
