/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Hauler;
import com.ispc.goliath.data.filter.HaulerFilter;
import java.util.List;

/**
 *
 * @author edgar
 */
public interface ExtendedHaulerDAO {

    public List<Hauler> findByFilter(HaulerFilter filter);

    public Long count(HaulerFilter filter);
}
