package com.ispc.goliath.model;

import com.ispc.goliath.data.dto.Configurator;
import com.ispc.goliath.service.CommunicationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class WebPortModelImpl implements WebPortModel {

    private static final Logger LOGGER = LoggerFactory.getLogger(WebPortModelImpl.class);

    @Autowired
    CommunicationService comunicationService;

    @Override
    public void setPortConfigurator(Configurator configurator) {
        try {
            this.comunicationService.addComunicationListener(configurator);
        } catch (Exception ex) {
            LOGGER.error(ex.getMessage(), ex);
        }
    }

}
