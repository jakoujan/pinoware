/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Form;
import com.ispc.goliath.data.filter.FormFilter;
import java.util.List;

/**
 *
 * @author edgar
 */
public interface ExtendedFormDAO {

    public List<Form> findByFilter(FormFilter filter);

    public Long count(FormFilter filter);
}
