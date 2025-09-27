/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.controller;

import com.ispc.goliath.data.entity.Port;
import com.ispc.goliath.data.filter.PortFilter;
import com.ispc.goliath.model.PortModel;
import com.ispc.slibrary.dto.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ports")
public class PortController {

    @Autowired
    PortModel portModel;

    @RequestMapping(value = "/unused", method = {RequestMethod.GET})
    public Response unused() {
        return this.portModel.getUnusedPorts();
    }

    @RequestMapping(value = "", method = {RequestMethod.POST})
    public Response list(@RequestBody PortFilter filter) {
        return this.portModel.getPortByFilter(filter);
    }

    @RequestMapping(value = "/list/active", method = {RequestMethod.GET})
    public Response list() {
        return this.portModel.getPortByActive();
    }

    @RequestMapping(value = "/save", method = {RequestMethod.POST})
    public Response save(@RequestBody Port port) {
        return this.portModel.savePort(port);
    }

    @RequestMapping(value = "/delete", method = {RequestMethod.POST})
    public Response delete(@RequestBody Port port) {
        return this.portModel.deletePort(port);
    }

    @RequestMapping(value = "/check/portname", method = {RequestMethod.GET})
    public Response checkPortName(@RequestParam("portname") String portname) {
        return this.portModel.checkPortname(portname);
    }

}
