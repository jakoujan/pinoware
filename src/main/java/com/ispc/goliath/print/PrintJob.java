/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.print;

import com.ispc.goliath.data.entity.Ticket;
import java.io.FileNotFoundException;
import java.io.IOException;
import net.sf.jasperreports.engine.JRException;

/**
 *
 * @author edgar
 */
public interface PrintJob {

    public void print(Ticket ticket) throws JRException, FileNotFoundException, IOException;
}
