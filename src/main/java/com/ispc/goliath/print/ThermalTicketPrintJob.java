/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.print;

import com.ispc.goliath.configuration.TicketConfig;
import com.ispc.goliath.data.entity.Ticket;
import com.ispc.goliath.data.entity.WeightTicket;
import com.ispc.slibrary.helper.DateHelper;
import io.github.escposjava.print.Printer;
import io.github.escposjava.print.exceptions.QRCodeException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import net.sf.jasperreports.engine.JRException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author edgar
 */
public class ThermalTicketPrintJob implements PrintJob {

    private static final Logger LOGGER = LoggerFactory.getLogger(ThermalTicketPrintJob.class);
    private final TicketConfig config;

    public ThermalTicketPrintJob(TicketConfig config) {
        this.config = config;
    }

    @Override
    public void print(Ticket ticket) throws JRException, FileNotFoundException, IOException {
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat hourformatter = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        DecimalFormat f = (DecimalFormat) NumberFormat.getInstance(Locale.US);
        DecimalFormatSymbols symbols = f.getDecimalFormatSymbols();

        symbols.setGroupingSeparator(',');
        f.setDecimalFormatSymbols(symbols);

        Printer printer = new USBPrinter(config);
        io.github.escposjava.PrinterService ps = new io.github.escposjava.PrinterService(printer);
        ps.init();
        ps.setTextAlignCenter();
        if (!ticket.isPublicScale()) {
            LOGGER.info(config.getLogoPath());
            ps.printImage(config.getLogoPath());
            ps.lineBreak(3);
            ps.setTextSize2W();
            ps.printLn(config.getBussinesName());
        }
        ps.setTextSizeNormal();
        ps.printLn(config.getAddress());
        /*   Texto agregado para recicley   */
//        ps.lineBreak(2);
//        ps.setTextTypeBold();
//        ps.printLn("atencionplantas@recicleymx.com");

        /*   ---------------------------- */
        ps.lineBreak(5);
        ps.setTextSizeNormal();
        ps.setTextAlignLeft();
        ps.setTextTypeBold();
        ps.print("Folio: ");
        ps.setTextTypeNormal();
        ps.print(String.format("%08d", ticket.getId()));
        ps.setTextTypeBold();
        ps.print("     Fecha: ");
        ps.setTextTypeNormal();
        ps.printLn(formatter.format(ticket.getDate()));
        ps.setTextTypeBold();
        ps.print("Operador:   ");
        ps.setTextTypeNormal();
        ps.printLn(ticket.getUser().toString());
        ps.lineBreak();
        ps.setTextTypeBold();
        ps.print("Compañia:   ");
        ps.setTextTypeNormal();
        ps.printLn(ticket.getCompany().getName());
        if (ticket.getType() == 1) {
            ps.setTextTypeBold();
            ps.print("Producto:   ");
            ps.setTextTypeNormal();
            ps.printLn(ticket.getProduct().getShortDescription());
        }
        ps.setTextTypeBold();
        ps.print("Placas:     ");
        ps.setTextTypeNormal();
        ps.printLn(ticket.getTruckId());
        ps.setTextTypeBold();
        ps.print("Transportista: ");
        ps.setTextTypeNormal();
        ps.printLn(ticket.getHauler().getName());
        if (ticket.getSource() != null) {
            ps.setTextTypeBold();
            ps.print("Origen:     ");
            ps.setTextTypeNormal();
            ps.printLn(ticket.getSource());
        }
        if (ticket.getDestination() != null) {
            ps.setTextTypeBold();
            ps.print("Destino:    ");
            ps.setTextTypeNormal();
            ps.printLn(ticket.getDestination());
        }
        ps.lineBreak(3);
        ps.setTextTypeBold();
        ps.print("Hora de entrada: ");
        ps.setTextTypeNormal();
        ps.print(ticket.getInputDate() != null ? hourformatter.format(ticket.getInputDate()) : "");
        ps.lineBreak();
        ps.setTextTypeBold();
        ps.print("Hora de salida:  ");
        ps.setTextTypeNormal();
        ps.print(ticket.getOutputDate() != null ? hourformatter.format(ticket.getOutputDate()) : "");
        ps.lineBreak(3);
        if (ticket.getType() == 1) {
            ps.setTextTypeBold();
            ps.print("   Peso Bruto:    ");
            ps.setTextTypeNormal();
            ps.printLn(f.format(ticket.getGrossWeight() != null ? ticket.getGrossWeight() : BigDecimal.ZERO));
            ps.lineBreak();
            ps.setTextTypeBold();
            ps.print("   Tara:          ");
            ps.setTextTypeNormal();
            ps.printLn(f.format(ticket.getTareWeight() != null ? ticket.getTareWeight() : BigDecimal.ZERO));
            ps.lineBreak();
            ps.setTextTypeBold();
            ps.print("   Peso Neto:     ");
            ps.setTextTypeNormal();
            ps.printLn(f.format(ticket.getNetWeight() != null ? ticket.getNetWeight() : BigDecimal.ZERO));
        } else {
            List<WeightTicket> collect = ticket.getWeights().stream().sorted((WeightTicket o1, WeightTicket o2) -> o1.getPosition().compareTo(o2.getPosition())).collect(Collectors.toList());

            WeightTicket[] weights = new WeightTicket[collect.size()];
            collect.toArray(weights);

            for (int p = 0; p < weights.length; p++) {
                WeightTicket weight = weights[p];
                LOGGER.info(String.valueOf(weight.getPosition()));
                ps.setTextTypeBold();
                ps.print(" Fecha y hora:    ");
                ps.setTextTypeNormal();
                ps.printLn(weight.getDate() != null ? hourformatter.format(weight.getDate()) : "");
                ps.setTextTypeBold();
                ps.print(" Tipo de pesaje:  ");
                ps.setTextTypeNormal();
                ps.printLn(weight.getType().getType());
                if (weight.getType().getId() == 1) {
                    ps.setTextTypeBold();
                    ps.print(" Producto:        ");
                    ps.setTextTypeNormal();
                    ps.printLn(weight.getProduct().getShortDescription());
                }
                ps.setTextTypeBold();
                ps.print(" Peso Registrado: ");
                ps.setTextTypeNormal();
                ps.printLn(f.format(weight.getWeight() != null ? weight.getWeight() : BigDecimal.ZERO));
            }
        }
        if (ticket.getNetWeight() != null && !ticket.getNetWeight().equals(BigDecimal.ZERO)) {
            ps.lineBreak(3);
            ps.setTextTypeBold();
            ps.print("   IMPORTE:     ");
            ps.setTextTypeNormal();
            ps.printLn("$ " + f.format(ticket.getNetWeight() != null ? ticket.getNetWeight().multiply(ticket.getProduct().getPurchasePrice()) : BigDecimal.ZERO));
        }
        ps.lineBreak(3);
        if (ticket.getInputDate() != null && ticket.getOutputDate() != null) {
            ps.setTextTypeBold();
            ps.print("Duración de descarga:  ");
            ps.setTextTypeNormal();
            ps.print(String.valueOf(DateHelper.getDateDiff(ticket.getInputDate(), ticket.getOutputDate(), TimeUnit.MINUTES)));
        }
        if (ticket.getObservation() != null) {
            ps.setTextTypeBold();
            ps.printLn("Observaciones: ");
            ps.setTextTypeNormal();
            ps.printLn(ticket.getObservation());
        }

        /*   Texto agregado para recicley   */
//        ps.setTextAlignRight();
//        ps.setTextTypeBold();
        //ps.lineBreak(3);
        //ps.printLn("www.recicley.com");
        /*   ----------------------------   */
        ps.lineBreak(2);
        try {
            ps.setTextAlignCenter();
            ps.printQRCode(ticket.getHash(), 350);
        } catch (QRCodeException ex) {
            LOGGER.error("Error al generar el codigo QR", ex);
        }
        ps.lineBreak(4);
        ps.setTextAlignRight();
        ps.setTextTypeBold();
        ps.setTextFontB();
        ps.printLn("SPC Goliat Camionero 2021");
        ps.printLn("www.ispc.com.mx");
        ps.lineBreak(5);
        ps.cutFull();
        ps.close();
    }

}
