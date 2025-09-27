/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.service;

import com.ispc.goliath.data.entity.ImageTicket;
import com.ispc.goliath.data.entity.Ticket;
import java.io.File;
import java.io.IOException;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OdooService {

    @Value("${services.odoo.endpoint}")
    private String endpoint;
    @Value("${services.odoo.hash}")
    private String securityHash;

    @Autowired
    private RestTemplate restTemplate;

    public boolean send(Ticket ticket) throws CloneNotSupportedException, IOException {
        //OdooTicketDTO t = OdooTicketDTO.transfer(ticket);
        //t.setSecurity_hash(securityHash);
        Ticket t = (Ticket) ticket.clone();
        List<com.ispc.goliath.data.entity.Module> modules = t.getUser().getModules();
        t.getUser().setModules(null);
        Iterator<ImageTicket> iterator = t.getImages().iterator();
        while (iterator.hasNext()) {
            ImageTicket image = iterator.next();
            File file = new File(image.getPath());
            byte[] bimage = FileUtils.readFileToByteArray(file);
            image.setB64Image(Base64.getEncoder().encodeToString(bimage));
        }
        ResponseEntity<String> response = this.restTemplate.postForEntity(endpoint, t, String.class);
        ticket.getUser().setModules(modules);
        return true;
    }

}
