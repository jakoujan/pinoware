/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.data.entity.Hauler;
import com.ispc.goliath.data.filter.HaulerFilter;
import com.ispc.slibrary.dto.Response;

/**
 *
 * @author edgar
 */
public interface HaulerModel {

    public Response getByFilter(HaulerFilter filter);

    public Response save(Hauler hauler);

    public Response delete(Hauler hauler);
}
