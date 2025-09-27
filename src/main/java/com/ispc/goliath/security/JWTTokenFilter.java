/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.security;

import com.ispc.goliath.Constants;
import com.ispc.goliath.service.UserDetailService;
import java.io.IOException;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class JWTTokenFilter extends OncePerRequestFilter {

    private final static Logger LOGGER = LoggerFactory.getLogger(JWTTokenFilter.class);

    @Autowired
    JWTProvider provider;

    @Autowired
    UserDetailService userDetailService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            String token = this.getToken(request);
            if (token != null && this.provider.validateToken(token)) {
                String userNameFromToken = this.provider.getUserNameFromToken(token);
                UserDetails details = this.userDetailService.loadUserByUsername(userNameFromToken);
                UsernamePasswordAuthenticationToken auth
                        = new UsernamePasswordAuthenticationToken(details.getUsername(), details.getPassword(),
                                details.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        } catch (UsernameNotFoundException e) {
            LOGGER.error(e.getMessage(), e);
        }
        filterChain.doFilter(request, response);
    }

    private String getToken(HttpServletRequest request) {
        String header = request.getHeader(Constants.AUTHORIZATION);

        if (header != null && header.startsWith(Constants.BEARER)) {
            return header.replace(Constants.BEARER, "");
        }

        return null;
    }
}
