/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.view;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author edgar
 */
@Entity
@Table(name = "STOCK_MOVEMENT_DETAIL")
@NamedQueries({
    @NamedQuery(name = "StockMovementDetail.findAll", query = "SELECT s FROM StockMovementDetail s")})
public class StockMovementDetail implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "ID")
    private Integer id;
    @Column(name = "NAME")
    private String name;
    @Column(name = "USER_ID")
    private String userId;
    @Column(name = "TICKET_ID")
    private Integer ticketId;
    @Column(name = "CURRENT_STOCK")
    private BigDecimal currentStock;
    @Column(name = "QUANTITY")
    private BigDecimal quantity;
    @Column(name = "MOVEMENT_TYPE")
    private Short movementType;
    @Column(name = "MOVEMENT_DATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date movementDate;
    @Column(name = "STOCK_ID")
    private Integer stockId;
    @Column(name = "IMAGE_NUMBER")
    private Integer imageNumber;

    public StockMovementDetail() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Integer getTicketId() {
        return ticketId;
    }

    public void setTicketId(Integer ticketId) {
        this.ticketId = ticketId;
    }

    public BigDecimal getCurrentStock() {
        return currentStock;
    }

    public void setCurrentStock(BigDecimal currentStock) {
        this.currentStock = currentStock;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public Short getMovementType() {
        return movementType;
    }

    public void setMovementType(Short movementType) {
        this.movementType = movementType;
    }

    public Date getMovementDate() {
        return movementDate;
    }

    public void setMovementDate(Date movementDate) {
        this.movementDate = movementDate;
    }

    public Integer getStockId() {
        return stockId;
    }

    public void setStockId(Integer stockId) {
        this.stockId = stockId;
    }

    public Integer getImageNumber() {
        return imageNumber;
    }

    public void setImageNumber(Integer imageNumber) {
        this.imageNumber = imageNumber;
    }

}
