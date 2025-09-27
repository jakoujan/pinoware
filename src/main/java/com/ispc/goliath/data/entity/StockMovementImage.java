/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.entity;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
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
@Table(name = "STOCK_MOVEMENT_IMAGE")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "StockMovementImage.findAll", query = "SELECT s FROM StockMovementImage s"),
    @NamedQuery(name = "StockMovementImage.findById", query = "SELECT s FROM StockMovementImage s WHERE s.id = :id"),
    @NamedQuery(name = "StockMovementImage.findByName", query = "SELECT s FROM StockMovementImage s WHERE s.name = :name")})
public class StockMovementImage implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "ID")
    private Integer id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "STOCK_MOVEMENT", nullable = false)
    private StockMovement stockMovement;
    @Basic(optional = false)
    @Lob
    @Column(name = "PATH")
    private String path;
    @Basic(optional = false)
    @Column(name = "NAME")
    private String name;

    public StockMovementImage() {
    }

    public StockMovementImage(Integer id) {
        this.id = id;
    }

    public StockMovementImage(Integer id, String path, String name) {
        this.id = id;
        this.path = path;
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public StockMovement getStockMovement() {
        return stockMovement;
    }

    public void setStockMovement(StockMovement stockMovement) {
        this.stockMovement = stockMovement;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
        if (!(object instanceof StockMovementImage)) {
            return false;
        }
        StockMovementImage other = (StockMovementImage) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.ispc.goliath.data.entity.StockMovementImage[ id=" + id + " ]";
    }

}
