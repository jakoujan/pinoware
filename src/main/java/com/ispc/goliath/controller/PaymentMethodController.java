/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.controller;

import com.ispc.goliath.data.entity.PaymentMethod;
import com.ispc.goliath.data.filter.PaymentMethodFilter;
import com.ispc.goliath.model.PaymentMethodModel;
import com.ispc.slibrary.dto.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payment/methods")
public class PaymentMethodController {

    @Autowired
    PaymentMethodModel paymentMethodModel;

    @PostMapping(value = "")
    public Response list(@RequestBody PaymentMethodFilter filter) {
        return this.paymentMethodModel.getByFilter(filter);
    }

    @PostMapping(value = "/save")
    public Response save(@RequestBody PaymentMethod paymentMethod) {
        return this.paymentMethodModel.save(paymentMethod);
    }

    @PostMapping(value = "/delete")
    public Response delete(@RequestBody PaymentMethod paymentMethod) {
        return this.paymentMethodModel.delete(paymentMethod);
    }

}
