/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.controller;

import com.ispc.goliath.data.entity.Form;
import com.ispc.goliath.data.filter.FormFilter;
import com.ispc.goliath.model.FormModel;
import com.ispc.slibrary.dto.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/forms")
public class FormController {

    @Autowired
    FormModel formModel;

    @PostMapping(value = "")
    public Response list(@RequestBody FormFilter filter) {
        return this.formModel.getByFilter(filter);
    }

    @PostMapping(value = "/save")
    public Response save(@RequestBody Form form) {
        return this.formModel.save(form);
    }

    @PostMapping(value = "/delete")
    public Response delete(@RequestBody Form form) {
        return this.formModel.delete(form);
    }

}
