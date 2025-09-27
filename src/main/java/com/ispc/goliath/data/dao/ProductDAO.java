/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Product;
import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

public interface ProductDAO extends PagingAndSortingRepository<Product, Integer>, ExtendedProductDAO {

    public List<Product> getByShortDescription(String text);

    public List<Product> findByActive(Boolean active);

    public List<Product> findByShortDescriptionContainingIgnoreCaseAndActive(String text, Boolean active, Pageable pageable);

    public List<Product> findByShortDescriptionContainingIgnoreCaseAndActive(String text, Boolean active);

    @Query("SELECT p FROM Product p WHERE p.active = :active AND p.editable = :editable")
    public Iterable<Product> findByActiveAndEditable(@Param("active") Boolean active, @Param("editable") Boolean editable);

}
