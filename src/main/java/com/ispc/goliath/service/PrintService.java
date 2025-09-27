/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.service;

import com.ispc.goliath.configuration.Configuration;
import com.ispc.goliath.data.entity.Ticket;
import com.ispc.goliath.print.JRTicketPrintJob;
import com.ispc.goliath.print.PrintJob;
import com.ispc.goliath.print.SerialPrinterPrintJob;
import com.ispc.goliath.print.ThermalTicketPrintJob;
import java.io.FileNotFoundException;
import java.io.IOException;
import net.sf.jasperreports.engine.JRException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PrintService {

    public static final Integer MID_PAPER = 1;

    @Autowired
    Configuration configuration;

    public void print(Ticket ticket) throws JRException, FileNotFoundException, IOException {
        PrintJob pj;
        switch (configuration.getTicket().getType()) {
            case 1: // MID_PAPER
                pj = new JRTicketPrintJob(configuration.getTicket());
                pj.print(ticket);
                break;
            case 2:
                pj = new ThermalTicketPrintJob(configuration.getTicket());
                pj.print(ticket);
                break;
            case 3: // text Serial
                pj = new SerialPrinterPrintJob(configuration.getSerialPrintConfig(), configuration.getTicket());
                pj.print(ticket);
                break;
        }

    }

    public void print(Ticket ticket, int copies) throws JRException, FileNotFoundException, IOException {
        for (int i = 1; i <= copies; i++) {
            this.print(ticket);
        }
    }
}
