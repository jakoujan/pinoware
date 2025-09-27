/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Configuration {

    @Autowired
    private TicketConfig ticket;
    @Autowired
    private SmtpConfig smtp;
    @Autowired
    private SerialPrinterPortConfig serialPrintConfig;
    @Autowired
    private CameraConfiguration cameraConfig;
    @Autowired
    private OdooConfiguration odooConfig;

    public Configuration() {
        this.ticket = new TicketConfig();
        this.smtp = new SmtpConfig();
        this.serialPrintConfig = new SerialPrinterPortConfig();
        this.cameraConfig = new CameraConfiguration();
        this.odooConfig = new OdooConfiguration();
    }

    public TicketConfig getTicket() {
        return ticket;
    }

    public void setTicket(TicketConfig ticket) {
        this.ticket.setAddress(ticket.getAddress());
        this.ticket.setBussinesName(ticket.getBussinesName());
        this.ticket.setLogoPath(ticket.getLogoPath());
        this.ticket.setPrinter(ticket.getPrinter());
        this.ticket.setTemplate(ticket.getTemplate());
        this.ticket.setType(ticket.getType());
    }

    public SmtpConfig getSmtp() {
        return smtp;
    }

    public void setSmtp(SmtpConfig smtp) {
        this.smtp.setAuthentication(smtp.getAuthentication());
        this.smtp.setHost(smtp.getHost());
        this.smtp.setPassword(smtp.getPassword());
        this.smtp.setPort(smtp.getPort());
        this.smtp.setSend(smtp.getSend());
        this.smtp.setStartTLSEnable(smtp.getStartTLSEnable());
        this.smtp.setUser(smtp.getUser());
    }

    public SerialPrinterPortConfig getSerialPrintConfig() {
        return serialPrintConfig;
    }

    public void setSerialPrintConfig(SerialPrinterPortConfig serialPrintConfig) {
        this.serialPrintConfig.setBaudRate(serialPrintConfig.getBaudRate());
        this.serialPrintConfig.setDataBits(serialPrintConfig.getDataBits());
        this.serialPrintConfig.setName(serialPrintConfig.getName());
        this.serialPrintConfig.setParity(serialPrintConfig.getParity());
        this.serialPrintConfig.setStopBits(serialPrintConfig.getStopBits());
    }

    public CameraConfiguration getCameraConfig() {
        return cameraConfig;
    }

    public void setCameraConfig(CameraConfiguration cameraConfig) {
        this.cameraConfig.setHeight(cameraConfig.getHeight());
        this.cameraConfig.setWidth(cameraConfig.getWidth());
    }

    public OdooConfiguration getOdooConfig() {
        return odooConfig;
    }

    public void setOdooConfig(OdooConfiguration odooConfiguration) {
        this.odooConfig.setActive(odooConfiguration.isActive());
        this.odooConfig.setEndpoint(odooConfiguration.getEndpoint());
        this.odooConfig.setHash(odooConfiguration.getHash());
    }

}
