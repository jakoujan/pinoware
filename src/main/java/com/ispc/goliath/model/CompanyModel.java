/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.data.entity.Company;
import com.ispc.goliath.data.filter.CompanyFilter;
import com.ispc.slibrary.dto.Response;

/**
 *
 * @author edgar
 */
public interface CompanyModel {

    public Response getByFilter(CompanyFilter filter);

    public Response save(Company company);

    public Response delete(Company company);
}
