/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.configuration;

import com.mcss.mcom.serial.PortConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SerialPrinterPortConfig extends PortConfig {

    @Autowired
    public SerialPrinterPortConfig(@Value("${ticket.serial.printer.name}") String name,
            @Value("${ticket.serial.printer.baudrate}") Integer baudRate,
            @Value("${ticket.serial.printer.parity}") Integer parity,
            @Value("${ticket.serial.printer.databits}") Integer dataBits,
            @Value("${ticket.serial.printer.stopbits}") Integer stopBits) {
        super(name, baudRate, parity, dataBits, stopBits);
    }
    
    public SerialPrinterPortConfig() {
    }
}
