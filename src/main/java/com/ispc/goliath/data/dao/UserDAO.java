/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.data.dao;

import com.ispc.goliath.data.entity.User;
import java.util.Optional;
import org.springframework.data.repository.CrudRepository;

public interface UserDAO extends CrudRepository<User, Integer>, ExtendedUserDAO {

    public Optional<User> findByUsername(String username);

    public Iterable<User> findByActive(Boolean active);
}
