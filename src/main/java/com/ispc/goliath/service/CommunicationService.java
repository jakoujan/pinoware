/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.service;

import com.ispc.goliath.action.PortReaderAction;
import com.ispc.goliath.data.dto.Configurator;
import com.ispc.goliath.data.entity.Port;
import com.ispc.goliath.exception.BadDataConnectionException;
import com.mcss.mcom.Communicator;
import com.mcss.mcom.eth.EthernetCommunicator;
import com.mcss.mcom.serial.PortConfig;
import com.mcss.mcom.serial.PortData;
import com.mcss.mcom.serial.SerialCommunicator;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

@Service
public class CommunicationService {

    private static final Logger LOGGER = LoggerFactory.getLogger(CommunicationService.class);

    @Autowired
    private ApplicationContext applicationContext;

    private final Map<String, Communicator> communicators = new HashMap<>();

    public void addComunicationListener(Configurator configurator) throws BadDataConnectionException, Exception {
        Port port = configurator.getPort();
        if (!this.communicators.containsKey(configurator.getTopic())) {
            LOGGER.info(port.toString());
            Communicator communicator = null;
            PortReaderAction action = this.applicationContext.getBean(PortReaderAction.class);
            action.setConfigurator(configurator);
            switch (configurator.getPort().getType()) {
                case Communicator.ETHERNET_TYPE:
                    communicator = new EthernetCommunicator(port.getIpAddress(), port.getPort(), action, 1000);
                    break;
                case Communicator.SERIAL_TYPE:
                    PortConfig config = new PortConfig(port.getName(), port.getBaudrate(),
                            PortData.findParity(port.getParity()), port.getDatabits(),
                            PortData.findStopBits(port.getStopbits()));
                    communicator = new SerialCommunicator(config, action);
                    break;
            }
            if (communicator != null) {
                this.communicators.put(configurator.getTopic(), communicator);
                communicator.connect();
            } else {
                throw new BadDataConnectionException("Hubo un error al inicializar el comunicador");
            }
        } else {
            this.communicators.get(configurator.getTopic()).getAction().reset();
        }
    }

    @PreDestroy
    public void destroy() {
        this.communicators.forEach((topic, communicator) -> {
            try {
                communicator.disconnect();
            } catch (Exception ex) {
                LOGGER.error(ex.getMessage(), ex);
            }
        });
    }

}
