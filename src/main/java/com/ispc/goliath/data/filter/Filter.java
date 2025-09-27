/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.filter;

import com.ispc.goliath.data.entity.User;
import com.ispc.slibrary.helper.DateHelper;
import java.util.Date;

public class Filter<T> {

    protected T entity;
    protected int page;
    protected int rows;
    protected int current;
    protected User currentUser;
    protected boolean pageable;
    private Date startDate;
    private Date endDate;

    public T getEntity() {
        return entity;
    }

    public void setEntity(T entity) {
        this.entity = entity;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getRows() {
        return rows;
    }

    public void setRows(int rows) {
        this.rows = rows;
    }

    public int getCurrent() {
        return current;
    }

    public void setCurrent(int current) {
        this.current = current;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(User currentUser) {
        this.currentUser = currentUser;
    }

    public boolean isPageable() {
        return pageable;
    }

    public void setPageable(boolean pageable) {
        this.pageable = pageable;
    }

    public Date getStartDate() {
        return DateHelper.prepareDateForBetweenStart(startDate);
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return DateHelper.prepareDateForBetweenEnd(endDate);
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

}
