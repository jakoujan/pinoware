/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dto;

import com.ispc.goliath.data.entity.Port;

/**
 *
 * @author edgar
 */
public class Configurator implements java.io.Serializable {

    private Port port;
    private String topic;

    public Configurator() {
    }

    public Port getPort() {
        return port;
    }

    public void setPort(Port port) {
        this.port = port;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    @Override
    public String toString() {
        return "Configurator{" + "topic=" + topic + '}';
    }

}
