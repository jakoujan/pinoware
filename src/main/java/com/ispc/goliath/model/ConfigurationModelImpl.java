package com.ispc.goliath.model;

import com.ispc.goliath.Constants;
import com.ispc.goliath.configuration.Configuration;
import com.ispc.slibrary.dto.Response;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Properties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ConfigurationModelImpl implements ConfigurationModel {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationModelImpl.class);
    public static final String CONFIG_FILE = "configuration.properties";

    @Autowired
    Configuration configuration;

    @Override
    public Response getConfiguration() {
        Response response = Response.getInstance();
        response.addField(Constants.CONFIGURATION, this.configuration);
        return response;
    }

    @Override
    public Response save(Configuration configuration) {
        Response response = Response.getInstance();
        this.configuration.setSmtp(configuration.getSmtp());
        this.configuration.setTicket(configuration.getTicket());
        this.configuration.setSerialPrintConfig(configuration.getSerialPrintConfig());
        this.configuration.setCameraConfig(configuration.getCameraConfig());
        this.configuration.setOdooConfig(configuration.getOdooConfig());

        Properties prop = new Properties();
        try (OutputStream out = new FileOutputStream(CONFIG_FILE)) {
            prop.setProperty("ticket.logo", this.configuration.getTicket().getLogoPath());
            prop.setProperty("ticket.type", String.valueOf(this.configuration.getTicket().getType()));
            prop.setProperty("ticket.bussinesname", this.configuration.getTicket().getBussinesName());
            prop.setProperty("ticket.printer", this.configuration.getTicket().getPrinter());
            prop.setProperty("ticket.template", this.configuration.getTicket().getTemplate());
            prop.setProperty("ticket.address", this.configuration.getTicket().getAddress());

            prop.setProperty("spring.mail.password", this.configuration.getSmtp().getPassword());
            prop.setProperty("spring.mail.send", String.valueOf(this.configuration.getSmtp().getSend()));
            prop.setProperty("spring.mail.properties.mail.smtp.starttls.enable", String.valueOf(this.configuration.getSmtp().getStartTLSEnable()));
            prop.setProperty("spring.mail.username", this.configuration.getSmtp().getUser());
            prop.setProperty("spring.mail.host", this.configuration.getSmtp().getHost());
            prop.setProperty("spring.mail.properties.mail.smtp.auth", String.valueOf(this.configuration.getSmtp().getAuthentication()));
            prop.setProperty("spring.mail.port", String.valueOf(this.configuration.getSmtp().getPort()));

            prop.setProperty("ticket.serial.printer.name", this.configuration.getSerialPrintConfig().getName());
            prop.setProperty("ticket.serial.printer.baudrate", String.valueOf(this.configuration.getSerialPrintConfig().getBaudRate()));
            prop.setProperty("ticket.serial.printer.parity", String.valueOf(this.configuration.getSerialPrintConfig().getParity().getId()));
            prop.setProperty("ticket.serial.printer.databits", String.valueOf(this.configuration.getSerialPrintConfig().getDataBits()));
            prop.setProperty("ticket.serial.printer.stopbits", String.valueOf(this.configuration.getSerialPrintConfig().getStopBits().getId()));

            prop.setProperty("camera.image.width", String.valueOf(this.configuration.getCameraConfig().getWidth()));
            prop.setProperty("camera.image.height", String.valueOf(this.configuration.getCameraConfig().getHeight()));

            prop.setProperty("services.odoo.active", String.valueOf(this.configuration.getOdooConfig().isActive()));
            prop.setProperty("services.odoo.endpoint", String.valueOf(this.configuration.getOdooConfig().getEndpoint()));
            prop.setProperty("services.odoo.hash", String.valueOf(this.configuration.getOdooConfig().getHash()));

            prop.store(out, "Archivo de configuración del sistema");
            response.setMessage("Configuración guardada correctamente");
            response.addField(Constants.CONFIGURATION, this.configuration);
        } catch (IOException ex) {
            LOGGER.error("Error al guardar la configuración", ex);
            response.setCode(500);
            response.setStatus(Response.RESPONSE_NOT_OK);
            response.setMessage("Error al guardar la configuración: " + ex.getMessage());
        }

        return response;
    }


}
