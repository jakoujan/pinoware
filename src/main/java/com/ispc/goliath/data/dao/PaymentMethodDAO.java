/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.PaymentMethod;
import org.springframework.data.repository.CrudRepository;

/**
 *
 * @author edgar
 */
public interface PaymentMethodDAO extends CrudRepository<PaymentMethod, Integer>, ExtendedPaymentMethodDAO {

    public Iterable<PaymentMethod> findByActive(Boolean active);

}
