/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Form;
import org.springframework.data.repository.CrudRepository;

/**
 *
 * @author edgar
 */
public interface FormDAO extends CrudRepository<Form, Integer>, ExtendedFormDAO {

    public Iterable<Form> findByActive(Boolean active);

}
