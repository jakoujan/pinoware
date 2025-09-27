/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.action;

import com.ispc.goliath.data.dto.Configurator;
import com.mcss.mcom.action.ReaderAction;
import com.mcss.mcom.dto.Read;
import java.math.BigDecimal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class PortReaderAction implements ReaderAction {

    private static final Logger LOGGER = LoggerFactory.getLogger(PortReaderAction.class);

    @Autowired
    private SimpMessageSendingOperations messagingTemplate;

    Configurator configurator;
    private String last = "";

    private boolean mtType = false;

    public PortReaderAction() {
        LOGGER.info("Se crea reader");
    }

    public void setConfigurator(Configurator configurator) {
        this.configurator = configurator;
        this.mtType = configurator.getPort().isMtType();
        LOGGER.info(configurator.toString());
    }

    @Override
    public void doTask(String line) {
        String data = "";
        try {
            //if (line.contains("GROSS")) {
                LOGGER.info("line: [" + line + ']');
                data = line.replace(")8", "").replace(")0", "").replaceAll(PATTERN, "").trim();
                //data = line.replaceAll(PATTERN, "").trim();
                if (mtType) {
                    data = data.substring(0, data.length() - 2);
                }
                //LOGGER.info("line: [" + data + ']');
                if (!data.equals(last)) {

                    last = data;
                    Read read = new Read();
                    /*
                read.setValue(new BigDecimal(data).divide(BigDecimal.valueOf(100)));
                     */
                    read.setValue(new BigDecimal(data));
                    this.messagingTemplate.convertAndSend(configurator.getTopic(), read);
                    LOGGER.info("read: [" + read.getValue().toString() + ']');
                }
           // }

        } catch (Exception e) {
            LOGGER.error("Error en lectura: data: [" + data + ']', e);
        }
    }

    @Override
    public void reset() {
        this.last = "";
    }

    @Override
    public void doTask(byte[] buffer) {

    }
}
