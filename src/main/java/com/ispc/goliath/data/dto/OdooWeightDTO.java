/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dto;

import com.ispc.goliath.data.entity.Product;
import com.ispc.goliath.data.entity.Ticket;
import com.ispc.goliath.data.entity.User;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author edgar
 */
public class OdooWeightDTO {

    private int id;
    private Product product;
    private User user;
    private Date date;
    private Date inputDate;
    private Date outputDate;
    private BigDecimal tareWeight;
    private BigDecimal grossWeight;
    private BigDecimal netWeight;

    public OdooWeightDTO() {
    }

    static OdooWeightDTO transfer(Ticket ticket) {
        OdooWeightDTO w = new OdooWeightDTO();
        w.setDate(ticket.getDate());
        w.setGrossWeight(ticket.getGrossWeight());
        w.setId(ticket.getId());
        w.setInputDate(ticket.getInputDate());
        w.setNetWeight(ticket.getNetWeight());
        w.setOutputDate(ticket.getOutputDate());
        w.setProduct(ticket.getProduct());
//        String code = w.getProduct().getShortDescription();
//        w.getProduct().setShortDescription(w.getProduct().getLargeDescription());
//        w.getProduct().setLargeDescription(code);
        w.setTareWeight(ticket.getTareWeight());
        w.setUser(ticket.getUser());
        return w;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Date getInputDate() {
        return inputDate;
    }

    public void setInputDate(Date inputDate) {
        this.inputDate = inputDate;
    }

    public Date getOutputDate() {
        return outputDate;
    }

    public void setOutputDate(Date outputDate) {
        this.outputDate = outputDate;
    }

    public BigDecimal getTareWeight() {
        return tareWeight;
    }

    public void setTareWeight(BigDecimal tareWeight) {
        this.tareWeight = tareWeight;
    }

    public BigDecimal getGrossWeight() {
        return grossWeight;
    }

    public void setGrossWeight(BigDecimal grossWeight) {
        this.grossWeight = grossWeight;
    }

    public BigDecimal getNetWeight() {
        return netWeight;
    }

    public void setNetWeight(BigDecimal netWeight) {
        this.netWeight = netWeight;
    }

}
