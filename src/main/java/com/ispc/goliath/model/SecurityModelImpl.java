/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.Constants;
import com.ispc.goliath.data.dao.TicketDAO;
import com.ispc.goliath.data.dao.UserDAO;
import com.ispc.goliath.data.entity.User;
import com.ispc.goliath.security.JWTProvider;
import com.ispc.slibrary.dto.Response;
import java.util.Optional;
import javax.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.BeanIds;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class SecurityModelImpl implements SecurityModel {

    private static final Logger LOGGER = LoggerFactory.getLogger(SecurityModelImpl.class);
    private static final String INVALID_CREDENTIALS_MESSAGE = "Credenciales invalidas";

    @Autowired
    UserDAO userDAO;

    @Autowired
    TicketDAO ticketDAO;

    @Autowired
    JWTProvider provider;

    @Resource(name = BeanIds.AUTHENTICATION_MANAGER)
    private AuthenticationManager authManager;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Response login(User user) {
        Response response = Response.getInstance();
        LOGGER.info(this.passwordEncoder.encode(user.getPassword()));
        try {
            LOGGER.info(user.toString());
            UsernamePasswordAuthenticationToken authReq
                    = new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword());
            Authentication auth = authManager.authenticate(authReq);
            SecurityContextHolder.getContext().setAuthentication(auth);
            Optional<User> oUser = this.userDAO.findByUsername(user.getUsername());
            oUser.get().setPassword(null);
            response.addField(Constants.TOKEN, this.provider.generateToken(auth));
            response.addField(Constants.USER, oUser.get());
            //ActivationStatus activation = ActivationManager.getActivation(this.ticketDAO.count());
            //response.addField(Constants.ACTIVATION, activation);
        } catch (AuthenticationException ae) {
            response.setStatus(Response.RESPONSE_NOT_OK);
            response.setCode(Constants.USER_NOT_FOUND_CODE);
            response.setMessage(INVALID_CREDENTIALS_MESSAGE);
            response.setError(ae.getMessage());
        }
        return response;
    }

}
