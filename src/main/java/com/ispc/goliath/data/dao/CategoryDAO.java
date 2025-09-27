/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Category;
import java.util.List;
import org.springframework.data.repository.CrudRepository;

public interface CategoryDAO extends CrudRepository<Category, Integer> {
    
    @Override
    public List<Category> findAll();

    public Iterable<Category> findByActive(Boolean active);

}
