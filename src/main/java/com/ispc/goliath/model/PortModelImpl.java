/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.google.common.hash.Hashing;
import com.ispc.goliath.Constants;
import com.ispc.goliath.data.dao.PortDAO;
import com.ispc.goliath.data.entity.Port;
import com.ispc.goliath.data.filter.PortFilter;
import com.ispc.slibrary.dto.Response;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Transactional
public class PortModelImpl implements PortModel {

    private static final String PORT_SAVE_MESSAGE = "El puerto se guardo correctamente";
    private static final String PORT_SAVE_EXCEPTION_MESSAGE = "Ocurrio un error al guardar el puerto";
    private static final String PORT_DELETE_MESSAGE = "El puerto se elimino correctamente";
    private static final String PORT_DELETE_EXCEPTION_MESSAGE = "Ocurrio un error al eliminar el puerto";
    @Autowired
    PortDAO portDAO;

    @Override
    public Response getPortByFilter(PortFilter filter) {
        List<Port> ports = this.portDAO.findByFilter(filter);
        Response response = Response.getInstance();
        response.addField(Constants.PORT_LIST, ports);
        return response;
    }

    @Override
    public Response savePort(Port port) {
        Response response = Response.getInstance();
        try {
            if (port.getId() == null || port.getId() == 0) {
                String sha256hex = Hashing.sha256()
                        .hashString(port.getDescription(), StandardCharsets.UTF_8)
                        .toString();
                port.setHash(sha256hex);
            }
            port.setActive(Boolean.TRUE);
            Port us = this.portDAO.save(port);
            response.setMessage(PORT_SAVE_MESSAGE);
            response.setCode(Constants.SAVED_CORRECT);
        } catch (Exception e) {
            response.setMessage(PORT_SAVE_EXCEPTION_MESSAGE);
            response.setCode(Constants.SAVED_EXCEPTION_CORRECT);
            response.setStatus(Response.RESPONSE_NOT_OK);
        }
        return response;
    }

    @Override
    public Response checkPortname(String portname) {
        Response response = Response.getInstance();

        Port port = this.portDAO.findByName(portname);
        if (port == null) {
            response.setCode(Constants.EXIST_CODE);
        } else {
            response.setCode(Constants.NOT_EXIST_CODE);
        }
        return response;
    }

    @Override
    public Response deletePort(Port port) {
        Response response = Response.getInstance();
        try {
            port.setActive(Boolean.FALSE);
            Port us = this.portDAO.save(port);
            response.setMessage(PORT_DELETE_MESSAGE);
            response.setCode(Constants.SAVED_CORRECT);
        } catch (Exception e) {
            response.setMessage(PORT_DELETE_EXCEPTION_MESSAGE);
            response.setCode(Constants.SAVED_EXCEPTION_CORRECT);
            response.setStatus(Response.RESPONSE_NOT_OK);
        }
        return response;
    }

    @Override
    public Response getUnusedPorts() {
        List<Port> ports = this.portDAO.findByUnused();
        Response response = Response.getInstance();
        response.addField(Constants.PORT_LIST, ports);
        return response;
    }

    @Override
    public Response getPortByActive() {
        List<Port> ports = this.portDAO.findByActive(Boolean.TRUE);
        Response response = Response.getInstance();
        response.addField(Constants.PORT_LIST, ports);
        return response;
    }

}
