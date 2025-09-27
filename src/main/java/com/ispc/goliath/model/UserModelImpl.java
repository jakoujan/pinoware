/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.Constants;
import com.ispc.goliath.data.dao.UserDAO;
import com.ispc.goliath.data.entity.User;
import com.ispc.goliath.data.filter.UserFilter;
import com.ispc.slibrary.dto.Response;
import java.util.Optional;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserModelImpl implements UserModel {

    private static final String SAVE_MESSAGE = "El registro se guardo correctamente";
    private static final String SAVE_EXCEPTION_MESSAGE = "Ocurrio un error al guardar el registro";
    private static final String DELETE_MESSAGE = "El registro se elimino correctamente";
    private static final String DELETE_EXCEPTION_MESSAGE = "Ocurrio un error al eliminar el registro";

    
    @Autowired
    UserDAO userDAO;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Response getUsers(UserFilter filter) {
        Response response = Response.getInstance();
        response.addField(Constants.DATA, this.userDAO.findByFilter(filter));
        response.addField(Constants.COUNT, this.userDAO.count(filter));
        return response;
    }

    @Override
    @Transactional
    public Response save(User user) {
        if (user.getId().equals(0)) {
            user.setActive(Boolean.TRUE);
        }
        //user.setPassword(this.passwordEncoder.encode(user.getPassword()));
        this.userDAO.save(user);
        Response response = Response.getInstance();
        response.addField(Constants.USER, user);
        response.addField(Constants.PASSWORD, user.getPassword());
        return response;
    }

    @Override
    public Response checkUsername(String username) {
        Response response = Response.getInstance();

        Optional<User> ou = this.userDAO.findByUsername(username);
        if (ou.isPresent()) {
            response.setCode(Constants.USERNAME_EXIST_CODE);
        } else {
            response.setCode(Constants.USERNAME_NOT_EXIST_CODE);
        }
        return response;
    }

    @Override
    public Response delete(User user) {
        user.setActive(Boolean.FALSE);
        this.userDAO.save(user);
        Response response = Response.getInstance();
        response.setMessage(DELETE_MESSAGE);
        response.setCode(Constants.SAVED_CORRECT);
        return response;
    }

}
