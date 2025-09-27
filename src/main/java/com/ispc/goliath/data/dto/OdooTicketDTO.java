/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dto;

import com.ispc.goliath.data.entity.Company;
import com.ispc.goliath.data.entity.Hauler;
import com.ispc.goliath.data.entity.ImageTicket;
import com.ispc.goliath.data.entity.Port;
import com.ispc.goliath.data.entity.Product;
import com.ispc.goliath.data.entity.Ticket;
import com.ispc.goliath.data.entity.User;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author edgar
 */
public class OdooTicketDTO {

    private Integer id;
    private String securityHash;
    private int type;
    private String hash;
    private Company company;
    private Product product;
    private Port port;
    private User user;
    private int status;
    private Date date;
    private String purchaseOrder;
    private Date inputDate;
    private BigDecimal tareWeight;
    private Date outputDate;
    private BigDecimal grossWeight;
    private String truckId;
    private String operator;
    private String driverLicenseCode;
    private String source;
    private String destination;
    private String trailerCode;
    private BigDecimal netWeight;
    private String observation;
    private BigDecimal price;
    private Hauler hauler;
    private boolean applyAdjust;
    private BigDecimal adjust;
    private Integer adjustType;
    private Set<OdooWeightDTO> weights = new HashSet<>();
    private Set<ImageTicket> images;

    public OdooTicketDTO() {
    }

    public static OdooTicketDTO transfer(Ticket ticket) {
        OdooTicketDTO t = new OdooTicketDTO();
        t.setAdjust(ticket.getAdjust());
        t.setAdjustType(ticket.getAdjustType());
        t.setApplyAdjust(ticket.isApplyAdjust());
        t.setCompany(ticket.getCompany());
        t.setDate(ticket.getDate());
        t.setDestination(ticket.getDestination());
        t.setDriverLicenseCode(ticket.getDriverLicenseCode());
        t.setGrossWeight(ticket.getGrossWeight());
        t.setHash(ticket.getHash());
        t.setHauler(ticket.getHauler());
        t.setId(ticket.getId());
        t.setInputDate(ticket.getInputDate());
        t.setNetWeight(ticket.getNetWeight());
        t.setObservation(ticket.getObservation());
        t.setOperator(ticket.getOperator());
        t.setOutputDate(ticket.getOutputDate());
        t.setPort(ticket.getPort());
        t.setProduct(ticket.getProduct());
        t.setPurchaseOrder(ticket.getPurchaseOrder());
        t.setSource(ticket.getSource());
        t.setStatus(ticket.getStatus());
        t.setTareWeight(ticket.getTareWeight());
        t.setTrailerCode(ticket.getTrailerCode());
        t.setTruckId(ticket.getTruckId());
        t.setType(ticket.getType());
        t.setUser(ticket.getUser());
        t.setImages(ticket.getImages());
        t.getWeights().add(OdooWeightDTO.transfer(ticket));
        return t;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getSecurity_hash() {
        return securityHash;
    }

    public void setSecurity_hash(String securityHash) {
        this.securityHash = securityHash;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Port getPort() {
        return port;
    }

    public void setPort(Port port) {
        this.port = port;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getPurchaseOrder() {
        return purchaseOrder;
    }

    public void setPurchaseOrder(String purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
    }

    public Date getInputDate() {
        return inputDate;
    }

    public void setInputDate(Date inputDate) {
        this.inputDate = inputDate;
    }

    public BigDecimal getTareWeight() {
        return tareWeight;
    }

    public void setTareWeight(BigDecimal tareWeight) {
        this.tareWeight = tareWeight;
    }

    public Date getOutputDate() {
        return outputDate;
    }

    public void setOutputDate(Date outputDate) {
        this.outputDate = outputDate;
    }

    public BigDecimal getGrossWeight() {
        return grossWeight;
    }

    public void setGrossWeight(BigDecimal grossWeight) {
        this.grossWeight = grossWeight;
    }

    public String getTruckId() {
        return truckId;
    }

    public void setTruckId(String truckId) {
        this.truckId = truckId;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getDriverLicenseCode() {
        return driverLicenseCode;
    }

    public void setDriverLicenseCode(String driverLicenseCode) {
        this.driverLicenseCode = driverLicenseCode;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getTrailerCode() {
        return trailerCode;
    }

    public void setTrailerCode(String trailerCode) {
        this.trailerCode = trailerCode;
    }

    public BigDecimal getNetWeight() {
        return netWeight;
    }

    public void setNetWeight(BigDecimal netWeight) {
        this.netWeight = netWeight;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Hauler getHauler() {
        return hauler;
    }

    public void setHauler(Hauler hauler) {
        this.hauler = hauler;
    }

    public boolean isApplyAdjust() {
        return applyAdjust;
    }

    public void setApplyAdjust(boolean applyAdjust) {
        this.applyAdjust = applyAdjust;
    }

    public BigDecimal getAdjust() {
        return adjust;
    }

    public void setAdjust(BigDecimal adjust) {
        this.adjust = adjust;
    }

    public Integer getAdjustType() {
        return adjustType;
    }

    public void setAdjustType(Integer adjustType) {
        this.adjustType = adjustType;
    }

    public Set<OdooWeightDTO> getWeights() {
        return weights;
    }

    public void setWeights(Set<OdooWeightDTO> weights) {
        this.weights = weights;
    }

    public Set<ImageTicket> getImages() {
        return images;
    }

    public void setImages(Set<ImageTicket> images) {
        this.images = images;
    }

}
