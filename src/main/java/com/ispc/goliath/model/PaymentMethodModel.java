/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.data.entity.PaymentMethod;
import com.ispc.goliath.data.filter.PaymentMethodFilter;
import com.ispc.slibrary.dto.Response;

/**
 *
 * @author edgar
 */
public interface PaymentMethodModel {

    public Response getByFilter(PaymentMethodFilter filter);

    public Response save(PaymentMethod paymentMethod);

    public Response delete(PaymentMethod paymentMethod);
}
