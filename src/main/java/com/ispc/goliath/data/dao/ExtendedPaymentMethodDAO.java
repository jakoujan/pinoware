/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.PaymentMethod;
import com.ispc.goliath.data.filter.PaymentMethodFilter;
import java.util.List;

/**
 *
 * @author edgar
 */
public interface ExtendedPaymentMethodDAO {

    public List<PaymentMethod> findByFilter(PaymentMethodFilter filter);

    public Long count(PaymentMethodFilter filter);
}
