/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.data.entity.Form;
import com.ispc.goliath.data.filter.FormFilter;
import com.ispc.slibrary.dto.Response;

/**
 *
 * @author edgar
 */
public interface FormModel {

    public Response getByFilter(FormFilter filter);

    public Response save(Form form);

    public Response delete(Form form);
}
