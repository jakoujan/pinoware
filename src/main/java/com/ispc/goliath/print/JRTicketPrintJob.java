/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.print;

import com.ispc.goliath.configuration.TicketConfig;
import com.ispc.goliath.data.entity.Ticket;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.print.PrintService;
import javax.print.PrintServiceLookup;
import javax.print.attribute.HashPrintServiceAttributeSet;
import javax.print.attribute.PrintServiceAttributeSet;
import javax.print.attribute.standard.PrinterName;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRParameter;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRPrintServiceExporter;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimplePrintServiceExporterConfiguration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JRTicketPrintJob implements PrintJob {

    private static final Logger LOGGER = LoggerFactory.getLogger(JRTicketPrintJob.class);

    private final TicketConfig config;

    public JRTicketPrintJob(TicketConfig config) {
        this.config = config;
    }

    @Override
    public void print(Ticket ticket) throws JRException, FileNotFoundException {
        //InputStream inputStream = this.getClass().getClassLoader().getResourceAsStream(TICKET_TEMPLATE);
        InputStream inputStream = new FileInputStream(Paths.get(ticket.getForm().getUri()).toFile());
        JasperDesign jasperDesign = JRXmlLoader.load(inputStream);
        JasperReport jasperReport = JasperCompileManager.compileReport(jasperDesign);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, this.getParameters(ticket));
        PrintService[] services = PrintServiceLookup.lookupPrintServices(null, null);
        PrintService selectedService = null;

        if (services != null && services.length != 0) {
            for (PrintService service : services) {
                String existingPrinter = service.getName();
                if (existingPrinter.equals(this.config.getPrinter())) {
                    selectedService = service;
                    break;
                }
            }
        }

        PrintServiceAttributeSet printServiceAttributeSet = new HashPrintServiceAttributeSet();
        printServiceAttributeSet.add(new PrinterName(this.config.getPrinter(), null));

        JRPrintServiceExporter exporter = new JRPrintServiceExporter();
        SimplePrintServiceExporterConfiguration configuration = new SimplePrintServiceExporterConfiguration();
        configuration.setPrintServiceAttributeSet(printServiceAttributeSet);
        configuration.setPrintService(selectedService);
        configuration.setDisplayPageDialog(false);
        configuration.setDisplayPrintDialog(false);

        exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
        exporter.setConfiguration(configuration);

        if (selectedService != null) {
            try {
                exporter.exportReport();
            } catch (JRException e) {
                LOGGER.error("JasperReport Error: ", e);
            }
        } else {
            System.out.println("JasperReport Error: Printer not found!");
            LOGGER.error("Impresora no encontrada: " + this.config.getPrinter());
        }

    }

    private Map getParameters(Ticket ticket) {
        Map parameters = new HashMap();

        parameters.put("TICKET", ticket);
        parameters.put(JRParameter.REPORT_LOCALE, new Locale("es", "MX"));
        parameters.put("CONFIG", this.config);

        return parameters;
    }

}
