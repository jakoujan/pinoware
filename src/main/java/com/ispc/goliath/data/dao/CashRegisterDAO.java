/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.CashRegister;
import com.ispc.goliath.data.entity.User;
import java.util.Date;
import java.util.Optional;
import org.springframework.data.repository.PagingAndSortingRepository;

/**
 *
 * @author edgar
 */
public interface CashRegisterDAO extends PagingAndSortingRepository<CashRegister, Integer> {

    public Long countByUserAndMovementTypeAndMovementDate(User user, Integer type, Date date);

    public Optional<CashRegister> findByUserAndMovementTypeAndMovementDate(User user, Integer type, Date date);
}
