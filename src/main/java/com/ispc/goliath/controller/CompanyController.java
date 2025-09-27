/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.controller;

import com.ispc.goliath.data.entity.Company;
import com.ispc.goliath.data.filter.CompanyFilter;
import com.ispc.goliath.model.CompanyModel;
import com.ispc.slibrary.dto.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {

    @Autowired
    CompanyModel companyModel;

    @PostMapping(value = "")
    public Response list(@RequestBody CompanyFilter filter) {
        return this.companyModel.getByFilter(filter);
    }

    @PostMapping(value = "/save")
    public Response save(@RequestBody Company company) {
        return this.companyModel.save(company);
    }

    @PostMapping(value = "/delete")
    public Response delete(@RequestBody Company company) {
        return this.companyModel.delete(company);
    }

}
