/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.data.entity.Port;
import com.ispc.goliath.data.filter.PortFilter;
import com.ispc.slibrary.dto.Response;

/**
 *
 * @author edgar
 */
public interface PortModel {

    public Response getPortByFilter(PortFilter filter);

    public Response savePort(Port port);

    public Response checkPortname(String portname);

    public Response deletePort(Port port);

    public Response getUnusedPorts();

    public Response getPortByActive();
    
}
