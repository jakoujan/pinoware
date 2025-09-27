/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.print;

import com.ispc.goliath.configuration.SerialPrinterPortConfig;
import com.ispc.goliath.configuration.TicketConfig;
import com.ispc.goliath.data.entity.Ticket;
import com.mcss.mcom.Communicator;
import com.mcss.mcom.action.ReaderAction;
import com.mcss.mcom.serial.SerialCommunicator;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.logging.Level;
import net.sf.jasperreports.engine.JRException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author edgar
 */
public class SerialPrinterPrintJob implements PrintJob {

    private static final Logger LOGGER = LoggerFactory.getLogger(SerialPrinterPrintJob.class);
    private Communicator communicator;
    private TicketConfig ticketConfig;

    public SerialPrinterPrintJob(SerialPrinterPortConfig portConfig, TicketConfig ticketConfig) {
        try {
            this.ticketConfig = ticketConfig;
            this.communicator = new SerialCommunicator(portConfig, new ReaderAction() {
                @Override
                public void doTask(String as) {

                }

                @Override
                public void doTask(byte[] buffer) {
                }

                @Override
                public void reset() {
                }

            });
            this.communicator.connect();
        } catch (Exception ex) {
            LOGGER.error("Error al iniciar el job de impresión", ex);
            if (this.communicator.isConnected()) {
                try {
                    this.communicator.disconnect();
                } catch (Exception ex1) {
                }
            }
        }
    }

    @Override
    public void print(Ticket ticket) throws JRException, FileNotFoundException, IOException {
        try {
            SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
            SimpleDateFormat hourformatter = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            DecimalFormat f = (DecimalFormat) NumberFormat.getInstance(Locale.US);
            DecimalFormatSymbols symbols = f.getDecimalFormatSymbols();

            StringBuilder sb = new StringBuilder();
            sb.append(this.ticketConfig.getBussinesName()).append("\n");
            sb.append(this.ticketConfig.getAddress()).append("\n");
            sb.append("Ticket de recibo").append("\n");
            sb.append("----------------------------------").append("\n")
                    .append("\n");
            sb.append("Folio     : ").append(String.format("%08d", ticket.getId())).append("\n");
            sb.append("Placas    : ").append(ticket.getTruckId()).append("\n");
            sb.append("Fecha ent.: ").append(ticket.getInputDate() != null ? hourformatter.format(ticket.getInputDate()) : "").append("\n");
            sb.append("Fecha sal.: ").append(ticket.getOutputDate() != null ? hourformatter.format(ticket.getOutputDate()) : "").append("\n");
            sb.append("proveedor : ").append(ticket.getCompany().getName()).append("\n");
            sb.append("origen    : ").append(ticket.getSource()).append("\n");
            sb.append("linea t.  : ").append(ticket.getHauler().getName()).append("\n");
            sb.append("conductor : ").append(ticket.getOperator()).append("\n");
            sb.append("producto  : ").append(ticket.getProduct().getShortDescription()).append("\n");
            sb.append("obs.      : ").append(ticket.getObservation()).append("\n");
            sb.append("peso bruto: ").append(f.format(ticket.getGrossWeight() != null ? ticket.getGrossWeight() : BigDecimal.ZERO)).append("\n");
            sb.append("peso tara : ").append(f.format(ticket.getTareWeight() != null ? ticket.getTareWeight() : BigDecimal.ZERO)).append("\n");
            sb.append("peso neto : ").append(f.format(ticket.getNetWeight() != null ? ticket.getNetWeight() : BigDecimal.ZERO)).append("\n");
            sb.append("usuario   : ").append(ticket.getUser().getName()).append("\n");

            this.communicator.write(sb.toString().toUpperCase().getBytes());
            this.communicator.disconnect();
        } catch (Exception ex) {
            LOGGER.error("Error al ejecutar el job de impresión", ex);
            if (this.communicator.isConnected()) {
                try {
                    this.communicator.disconnect();
                } catch (Exception ex1) {
                }
            }

        }
    }

}
