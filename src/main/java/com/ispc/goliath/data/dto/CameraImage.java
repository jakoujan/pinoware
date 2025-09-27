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
public class CameraImage {

    private String description;
    private String base64Code;

    public CameraImage() {
    }

    public CameraImage(String description, String base64Code) {
        this.description = description;
        this.base64Code = base64Code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getBase64Code() {
        return base64Code;
    }

    public void setBase64Code(String base64Code) {
        this.base64Code = base64Code;
    }

}
