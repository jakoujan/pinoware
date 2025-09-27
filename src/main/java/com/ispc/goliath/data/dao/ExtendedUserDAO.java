/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.User;
import com.ispc.goliath.data.filter.UserFilter;
import java.util.List;

/**
 *
 * @author edgar
 */
public interface ExtendedUserDAO {

    public List<User> findByFilter(UserFilter filter);
    
    public Long count(UserFilter filter);
}
