/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ispc.goliath.Constants;
import com.ispc.goliath.data.dao.*;
import com.ispc.goliath.data.dto.CameraImage;
import com.ispc.goliath.data.entity.*;
import com.ispc.goliath.data.filter.TicketFilter;
import com.ispc.goliath.data.filter.TicketMultipleFilter;
import com.ispc.goliath.data.view.TicketMultipleView;
import com.ispc.goliath.data.view.TicketView;
import com.ispc.goliath.exporter.ExcelFileExporter;
import com.ispc.goliath.helper.HashGenerator;
import com.ispc.goliath.helper.ImageHelper;
import com.ispc.goliath.service.*;
import com.ispc.slibrary.dto.Response;
import net.sf.jasperreports.engine.JRException;
import org.hibernate.Hibernate;
import org.jboss.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;

@Component
@Transactional
public class TicketModelImpl implements TicketModel {

    private static final Logger LOGGER = Logger.getLogger(TicketModelImpl.class);

    @Value("${services.odoo.active:false}")
    private boolean odooInteraction;

    private static final String SAVE_MESSAGE = "El registro se guardo correctamente";
    private static final String SAVE_EXCEPTION_MESSAGE = "Ocurrio un error al guardar el registro";
    private static final String DELETE_MESSAGE = "El registro se elimino correctamente";
    private static final String DELETE_EXCEPTION_MESSAGE = "Ocurrio un error al eliminar el registro";

    @Value("${images.path}")
    String path;

    @Autowired
    TicketDAO ticketDAO;

    @Autowired
    ProductDAO productDAO;

    @Autowired
    SequenceService sequenceService;

    @Autowired
    PrintService printService;

    @Autowired
    CameraDAO cameraDAO;

    @Autowired
    CameraService cameraService;

    @Autowired
    OdooService odooService;

    @Autowired
    CompanyDAO companyDAO;

    @Autowired
    StockService stockService;

    @Autowired
    CashMovementsService cashMovementsService;

    @Autowired
    CashRegisterService cashRegisterService;

    @Autowired
    private PortDAO portDAO;

    @Override
    public Response getByFilter(TicketFilter filter) {
        List<TicketView> tickets = this.ticketDAO.findByFilter(filter);
        Response response = Response.getInstance();
        response.addField(Constants.DATA, tickets);
        response.addField(Constants.COUNT, this.ticketDAO.count(filter));

        // CHECAR QUE EL USUARIO CUENTE CON APERTURA DE CAJA DEL DIA
        response.addField(Constants.CASH_REGISTER_BY_DAY, this.cashRegisterService.checkCashRegisterSession());
        return response;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED)
    public Response save(Ticket ticket) {
        Response response = Response.getInstance();
        try {
            if (ticket.getId() == null) {
                ticket.setDate(new Date());
                ticket.setId(this.sequenceService.getNextId(Constants.TICKET));
                ticket.setInputDate(new Date());
                ticket.setHash(HashGenerator.generateTicketHash(ticket));
            }

            if (ticket.getProduct() == null) {
                ticket.setProduct(this.productDAO.findById(1).get());
            }

            if (ticket.getPayments() != null) {
                ticket.getPayments().forEach(payment -> {
                    payment.setTicket(ticket);
                });
            }
            if (!ticket.getProducts().isEmpty()) {
                ticket.getProducts().forEach(p -> {
                    p.setTicket(ticket);
                });
            }
            if (ticket.getImages() != null && !ticket.getImages().isEmpty()) {
                LOGGER.info("Image number:" + ticket.getImages().size());
                for (ImageTicket image : ticket.getImages()) {
                    try {
                        image.setTicket(ticket);
                        ImageHelper.saveImage(image, path);
                    } catch (IOException ex) {
                        LOGGER.error("Ocurrio un error al guardar la imagen", ex);
                        response.setMessage("Ocurrio un error al guardar la imagen: " + ex.getMessage());
                        response.setCode(Constants.SAVED_EXCEPTION_CORRECT);
                        response.setStatus(Response.RESPONSE_NOT_OK);
                        return response;
                    }
                }
            }
            if (ticket.getWeights() != null && !ticket.getWeights().isEmpty()) {
                BigDecimal maxWeight = BigDecimal.ZERO;
                ticket.getWeights().forEach((WeightTicket weight) -> {
                    weight.setTicket(ticket);
                    if (weight.getDate() == null) {
                        weight.setDate(new Date());
                    }
                    if (weight.getType().getId() == 2) {
                        ticket.setTareWeight(weight.getWeight());
                    }
                    if (weight.getWeight().compareTo(maxWeight) >= 1) {
                        ticket.setGrossWeight(weight.getWeight());
                    }
                });
            }
            var product = ticket.getProduct();
            var price = ticket.getTransaction() == 2 ? product.getPurchasePrice() : product.getSalePrice();
            ticket.setProductPrice(price);
            if (ticket.getTareWeight() != null && ticket.getGrossWeight() != null) {
                ticket.setOutputDate(new Date());
                ticket.setClose(Boolean.TRUE);
                ticket.setNetWeight(ticket.getGrossWeight().subtract(ticket.getTareWeight()));
                ticket.setStatus(Status.FINISH);
                if (!ticket.getProducts().isEmpty()) {
                    Ticket t = this.ticketDAO.save(ticket);
                    this.cashMovementsService.registerMovement(t);
                } else {
                    this.cashMovementsService.registerMovement(ticket);
                }
                if (!ticket.isPublicScale()) {
                    this.stockService.alterStock(ticket);
                }
            }
            LOGGER.info(ticket.getDate());
            Ticket t = this.ticketDAO.save(ticket);
            response.setMessage(SAVE_MESSAGE);
            response.setCode(Constants.SAVED_CORRECT);

            if (ticket.isPrint()) {
                this.printService.print(t, ticket.getCopies());
            }
            if (odooInteraction && t.getStatus() == Status.FINISH) {
                Hibernate.initialize(t.getCompany());
                Hibernate.initialize(t.getProduct());
                Hibernate.initialize(t.getPort());
                Hibernate.initialize(t.getUser());
                Hibernate.initialize(t.getVehicleType());
                Hibernate.initialize(t.getHauler());
                if (this.odooService.send(t)) {
                    t.setTransmitted(Boolean.TRUE);
                } else {
                    t.setTransmitted(Boolean.FALSE);
                }
                this.ticketDAO.save(t);
            }
        } catch (Exception e) {
            LOGGER.error(e.getMessage(), e);
            response.setMessage(SAVE_EXCEPTION_MESSAGE);
            response.setCode(Constants.SAVED_EXCEPTION_CORRECT);
            response.setStatus(Response.RESPONSE_NOT_OK);
        }
        return response;
    }

    @Override
    public Response delete(Ticket ticket) {
        Response response = Response.getInstance();
        try {
            ticket.setStatus(Status.DELETE);
            this.ticketDAO.save(ticket);
            response.setMessage(DELETE_MESSAGE);
            response.setCode(Constants.SAVED_CORRECT);
        } catch (Exception e) {
            response.setMessage(DELETE_EXCEPTION_MESSAGE);
            response.setCode(Constants.SAVED_EXCEPTION_CORRECT);
            response.setStatus(Response.RESPONSE_NOT_OK);
        }
        return response;
    }

    @Override
    public Response getTicket(Integer id) {
        Response response = Response.getInstance();
        Ticket ticket = this.ticketDAO.findById(id).get();

        if (ticket != null) {
            ticket.getImages().forEach(image -> {
                try {
                    image.setB64Image(ImageHelper.getb64Image(image));
                } catch (IOException ex) {
                    LOGGER.error("Error al cargar la imagen", ex);
                }
            });

            Iterator<ImageTicket> iterator = ticket.getImages().iterator();
            while (iterator.hasNext()) {
                try {
                    ImageTicket image = iterator.next();
                    image.setB64Image(ImageHelper.getb64Image(image));
                } catch (IOException ex) {
                    LOGGER.error("Error al cargar la imagen", ex);
                    iterator.remove();
                }
            }
            response.addField(Constants.TICKET, ticket);
        } else {
            response.setCode(404);
            response.setMessage("El ticket no se a encontrado");
        }

        return response;
    }

    @Override
    public Response reprint(Integer ticketId) {
        Response response = Response.getInstance();
        Ticket ticket = this.ticketDAO.findById(ticketId).get();

        if (ticket != null) {
            try {
                this.printService.print(ticket);
                response.setMessage("Se ha enviado a impresión el ticket");
                response.addField(Constants.TICKET, ticket);
            } catch (JRException | IOException ex) {
                response.setCode(505);
                response.setMessage("Ocurrio un error al imprimir el ticket: " + ex.getMessage());
                LOGGER.error("Ocurrio un error al imprimir el ticket", ex);
            }
        } else {
            response.setCode(404);
            response.setMessage("El ticket no se a encontrado");
        }

        return response;
    }

    @Override
    public Response export(TicketFilter filter) {
        Response response = Response.getInstance();
        try {
            List<Ticket> tickets = this.ticketDAO.findByFilterByExport(filter);
            response.addField(Constants.FILE, ExcelFileExporter.exportB64File(tickets));
            response.addField(Constants.COUNT, this.ticketDAO.count(filter));
        } catch (IOException ex) {
            LOGGER.error(ex.getMessage(), ex);
            response.setMessage("Error al generar el archivo: " + ex.getMessage());
            response.setCode(505);
        }
        return response;
    }

    @Override
    public Response getByFilterMultiple(TicketMultipleFilter filter) {
        Iterable<TicketMultipleView> tickets = this.ticketDAO.findByMultipleFilter(filter);
        Response response = Response.getInstance();
        response.addField(Constants.DATA, tickets);
        response.addField(Constants.COUNT, this.ticketDAO.countMultiple(filter));
        return response;
    }

    @Override
    public Response imagesFromCameras(Integer portId) {
        Set<CameraImage> images = new HashSet<>();
        Response response = Response.getInstance();
        Optional<Port> oPort = this.portDAO.findById(portId);
        if (oPort.isPresent()) {
            Iterable<Camera> cameras = this.cameraDAO.findByPort(oPort.get());
            for (Camera camera : cameras) {
                try {
                    images.add(this.cameraService.base64ImageDigestAuthentication(camera));
                } catch (IOException ex) {
                    LOGGER.error("Error al obtener la imagen", ex);
                }
            }
            response.addField(Constants.IMAGES, images);
        }
        return response;
    }

    @Override
    public Response multipleExport(TicketFilter filter) {
        Response response = Response.getInstance();
        try {
            List<Ticket> tickets = this.ticketDAO.findByFilterByExport(filter);
            response.addField(Constants.FILE, ExcelFileExporter.exportB64FileMultiple(tickets));
            response.addField(Constants.COUNT, this.ticketDAO.count(filter));
        } catch (IOException ex) {
            LOGGER.error(ex.getMessage(), ex);
            response.setMessage("Error al generar el archivo: " + ex.getMessage());
            response.setCode(505);
        }
        return response;
    }

    @Override
    public String mock(Ticket ticket) {
        ObjectMapper mapper = new ObjectMapper();
        String json = "";
        try {
            json = mapper.writeValueAsString(ticket);
        } catch (JsonProcessingException ex) {
        }
        LOGGER.info(json);
        return "OK";
    }

    @Override
    public Response report(TicketFilter filter) {
        Response response = Response.getInstance();
        try {
            List<Ticket> tickets = this.ticketDAO.findByFilterByExport(filter);
            response.addField(Constants.FILE, ExcelFileExporter.exportB64File(tickets));
            response.addField(Constants.COUNT, this.ticketDAO.count(filter));
        } catch (IOException ex) {
            LOGGER.error(ex.getMessage(), ex);
            response.setMessage("Error al generar el archivo: " + ex.getMessage());
            response.setCode(505);
        }
        return response;
    }
}
