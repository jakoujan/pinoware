package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.CashMovement;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface CashMovementDAO extends PagingAndSortingRepository<CashMovement, Integer>, ExtendedCashMovementDAO {

}
