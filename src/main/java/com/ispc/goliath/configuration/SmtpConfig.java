package com.ispc.goliath.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
@Component
public class SmtpConfig {

    @Value("${spring.mail.send}")
    private Boolean send;
    @Value("${spring.mail.host}")
    private String host;
    @Value("${spring.mail.username}")
    private String user;
    @Value("${spring.mail.password}")
    private String password;
    @Value("${spring.mail.port}")
    private Integer port;
    @Value("${spring.mail.properties.mail.smtp.auth}")
    private Boolean authentication;
    @Value("${spring.mail.properties.mail.smtp.starttls.enable}")
    private Boolean startTLSEnable;

    public SmtpConfig() {
    }

    public SmtpConfig(Boolean send, String host, String user, String password, Integer port, Boolean authentication, Boolean startTLSEnable) {
        this.send = send;
        this.host = host;
        this.user = user;
        this.password = password;
        this.port = port;
        this.authentication = authentication;
        this.startTLSEnable = startTLSEnable;
    }

    public Boolean getSend() {
        return send;
    }

    public void setSend(Boolean send) {
        this.send = send;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getPort() {
        return port;
    }

    public void setPort(Integer port) {
        this.port = port;
    }

    public Boolean getAuthentication() {
        return authentication;
    }

    public void setAuthentication(Boolean authentication) {
        this.authentication = authentication;
    }

    public Boolean getStartTLSEnable() {
        return startTLSEnable;
    }

    public void setStartTLSEnable(Boolean startTLSEnable) {
        this.startTLSEnable = startTLSEnable;
    }

}
