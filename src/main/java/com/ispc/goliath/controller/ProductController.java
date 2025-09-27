/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.controller;

import com.ispc.goliath.data.entity.Product;
import com.ispc.goliath.data.filter.ProductFilter;
import com.ispc.goliath.model.ProductModel;
import com.ispc.slibrary.dto.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    ProductModel productModel;

    @PostMapping(value = "")
    public Response list(@RequestBody ProductFilter filter) {
        return this.productModel.getByFilter(filter);
    }

    @PostMapping(value = "/save")
    public Response save(@RequestBody Product product) {
        return this.productModel.save(product);
    }

    @PostMapping(value = "/delete")
    public Response delete(@RequestBody Product product) {
        return this.productModel.delete(product);
    }

}
