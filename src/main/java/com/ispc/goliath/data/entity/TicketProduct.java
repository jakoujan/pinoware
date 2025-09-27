/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author edgar
 */
@Entity
@Table(name = "TICKET_PRODUCT")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TicketProduct.findAll", query = "SELECT t FROM TicketProduct t"),
    @NamedQuery(name = "TicketProduct.findById", query = "SELECT t FROM TicketProduct t WHERE t.id = :id"),
    @NamedQuery(name = "TicketProduct.findByWeight", query = "SELECT t FROM TicketProduct t WHERE t.weight = :weight"),
    @NamedQuery(name = "TicketProduct.findByWeightPosition", query = "SELECT t FROM TicketProduct t WHERE t.weightPosition = :weightPosition")})
public class TicketProduct implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "ID")
    private Integer id;
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TICKET", nullable = false)
    private Ticket ticket;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "PRODUCT", nullable = false)
    private Product product;
    @Basic(optional = false)
    @Column(name = "WEIGHT")
    private BigDecimal weight;
    @Basic(optional = false)
    @Column(name = "WEIGHT_POSITION")
    private int weightPosition;
    @Basic(optional = false)
    @Column(name = "AMOUNT")
    private BigDecimal amount;

    public TicketProduct() {
    }

    public TicketProduct(Integer id) {
        this.id = id;
    }

    public TicketProduct(Integer id, BigDecimal weight, int weightPosition) {
        this.id = id;
        this.weight = weight;
        this.weightPosition = weightPosition;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public int getWeightPosition() {
        return weightPosition;
    }

    public void setWeightPosition(int weightPosition) {
        this.weightPosition = weightPosition;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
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
        if (!(object instanceof TicketProduct)) {
            return false;
        }
        TicketProduct other = (TicketProduct) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.ispc.goliath.data.entity.TicketProduct[ id=" + id + " ]";
    }

}
