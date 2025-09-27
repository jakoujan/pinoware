/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Company;
import com.ispc.goliath.data.filter.CompanyFilter;
import java.util.List;

/**
 *
 * @author edgar
 */
public interface ExtendedCompanyDAO {

    public List<Company> findByFilter(CompanyFilter filter);

    public Long count(CompanyFilter filter);

}
