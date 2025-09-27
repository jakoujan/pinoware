/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.view;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "TICKET_MULTIPLE_VIEW", schema = "PUBLIC")
public class TicketMultipleView implements Serializable {

    private int ticketId;
    private int type;
    private Integer status;
    private int companyId;
    private String company;
    private String truckId;
    private Date ticketDate;
    private Long weightsCount;

    public TicketMultipleView() {
    }

    @Id
    @Column(name = "TICKET_ID", unique = true, nullable = false)
    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    @Column(name = "TICKET_TYPE", nullable = false)
    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Column(name = "STATUS", nullable = false)
    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    @Column(name = "COMPANY_ID", nullable = false)
    public int getCompanyId() {
        return companyId;
    }

    public void setCompanyId(int companyId) {
        this.companyId = companyId;
    }

    @Column(name = "COMPANY", nullable = false)
    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    @Column(name = "TRUCK_ID", nullable = false)
    public String getTruckId() {
        return truckId;
    }

    public void setTruckId(String truckId) {
        this.truckId = truckId;
    }

    @Temporal(TemporalType.DATE)
    @Column(name = "TICKET_DATE", nullable = false)
    public Date getTicketDate() {
        return ticketDate;
    }

    public void setTicketDate(Date ticketDate) {
        this.ticketDate = ticketDate;
    }

    @Column(name = "WEIGHTS_COUNT", nullable = false)
    public Long getWeightsCount() {
        return weightsCount;
    }

    public void setWeightsCount(Long weightsCount) {
        this.weightsCount = weightsCount;
    }

}
