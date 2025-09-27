/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Company;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface CompanyDAO extends PagingAndSortingRepository<Company, Integer>, ExtendedCompanyDAO {

    public List<Company> findByActive(Boolean active);

    
     @EntityGraph(attributePaths = {"category"})
     public List<Company> findByNameContainingIgnoreCaseAndActive(String name, Boolean active);
    
}
