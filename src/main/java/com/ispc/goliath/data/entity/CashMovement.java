/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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
@Table(name = "CASH_MOVEMENT")
@NamedQueries({
    @NamedQuery(name = "CashMovement.findAll", query = "SELECT c FROM CashMovement c")})
public class CashMovement implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "ID")
    private Integer id;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "AMOUNT")
    private BigDecimal amount;
    @Basic(optional = false)
    @Column(name = "MOVEMENT_DATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date movementDate;
    @Basic(optional = false)
    @Column(name = "CONCEPT")
    private String concept;
    @Basic(optional = false)
    @Column(name = "ACTIVE")
    private Boolean active;
    @JoinColumn(name = "MOVEMENT_TYPE", referencedColumnName = "ID")
    @ManyToOne(optional = false)
    private CashMovementType movementType;
    @JoinColumn(name = "PAYMENT_METHOD", referencedColumnName = "ID")
    @ManyToOne(optional = false)
    private PaymentMethod paymentMethod;
    @JoinColumn(name = "USER", referencedColumnName = "ID")
    @ManyToOne(optional = false)
    private User user;

    public CashMovement() {
    }

    public CashMovement(Integer id) {
        this.id = id;
    }

    public CashMovement(Integer id, BigDecimal amount, Date movementDate, String concept) {
        this.id = id;
        this.amount = amount;
        this.movementDate = movementDate;
        this.concept = concept;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Date getMovementDate() {
        return movementDate;
    }

    public void setMovementDate(Date movementDate) {
        this.movementDate = movementDate;
    }

    public String getConcept() {
        return concept;
    }

    public void setConcept(String concept) {
        this.concept = concept;
    }

    public CashMovementType getMovementType() {
        return movementType;
    }

    public void setMovementType(CashMovementType movementType) {
        this.movementType = movementType;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CashMovement)) {
            return false;
        }
        CashMovement other = (CashMovement) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.ispc.goliath.data.entity.CashMovement[ id=" + id + " ]";
    }

}
