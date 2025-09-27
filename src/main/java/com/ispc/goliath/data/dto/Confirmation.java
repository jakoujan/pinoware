/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dto;

/**
 *
 * @author edgar
 */
public class Confirmation implements java.io.Serializable {

    public static Confirmation getInstance() {
        return new Confirmation();
    }

    private String topic;
    private String status;
    private int code;

    public Confirmation() {
    }

    public Confirmation(String topic, String status, int code) {
        this.topic = topic;
        this.status = status;
        this.code = code;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

}
