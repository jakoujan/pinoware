/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.view.StockMovementDetail;
import java.util.List;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface StockMovementDetailDAO extends PagingAndSortingRepository<StockMovementDetail, Integer>, ExtendedStockMovementDetailDAO {

    public List<StockMovementDetail> findByStockId(Integer stockId);

}
