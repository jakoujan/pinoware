/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.Ticket;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface TicketDAO extends PagingAndSortingRepository<Ticket, Integer>, ExtendendedTicketDAO {

    @Override
    @EntityGraph(attributePaths = {"company", "product", "user", "vehicleType", "hauler", "company.category"})
    public Optional<Ticket> findById(Integer id);

}
