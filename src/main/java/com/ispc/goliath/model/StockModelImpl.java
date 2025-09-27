/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.Constants;
import com.ispc.goliath.data.dao.CameraDAO;
import com.ispc.goliath.data.dao.ProductDAO;
import com.ispc.goliath.data.dao.StockDAO;
import com.ispc.goliath.data.dao.StockMovementDAO;
import com.ispc.goliath.data.dao.StockMovementDetailDAO;
import com.ispc.goliath.data.dto.CameraImage;
import com.ispc.goliath.data.dto.StockTransfer;
import com.ispc.goliath.data.entity.Camera;
import com.ispc.goliath.data.entity.Port;
import com.ispc.goliath.data.entity.Product;
import com.ispc.goliath.data.entity.Stock;
import com.ispc.goliath.data.entity.StockMovement;
import com.ispc.goliath.data.entity.StockMovementImage;
import com.ispc.goliath.data.filter.CurrentStockFilter;
import com.ispc.goliath.data.filter.StockMovementDetailFilter;
import com.ispc.goliath.data.view.CurrentStock;
import com.ispc.goliath.enums.StockMovementEnum;
import com.ispc.goliath.exporter.ExcelFileExporter;
import com.ispc.goliath.helper.ImageHelper;
import com.ispc.goliath.service.CameraService;
import com.ispc.goliath.service.StockService;
import com.ispc.slibrary.dto.Response;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.transaction.Transactional;
import org.jboss.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class StockModelImpl implements StockModel {

    private static final Logger LOGGER = Logger.getLogger(StockModelImpl.class);

    @Value("${images.path}")
    String path;

    @Autowired
    StockDAO stockDAO;

    @Autowired
    ProductDAO productDAO;

    @Autowired
    StockMovementDAO stockMovementDAO;

    @Autowired
    StockMovementDetailDAO stockMovementDetailDAO;

    @Autowired
    StockService stockService;

    @Autowired
    CameraDAO cameraDAO;

    @Autowired
    CameraService cameraService;

    @Override
    @Transactional
    public Response save(CurrentStock stock) {
        Response response = Response.getInstance();
        this.stockService.alterStock(stock);
        response.setMessage("El inventario del producto se ha guardado con exito");
        response.addField(Constants.ENTITY, stock);
        return response;
    }

    @Override
    public Response getStocks(CurrentStockFilter filter) {
        Response response = Response.getInstance();
        response.addField(Constants.DATA, this.stockDAO.findByFilter(filter));
        response.addField(Constants.COUNT, this.stockDAO.count(filter));
        return response;
    }

    @Override
    public Response initialize(CurrentStockFilter filter) {
        Response response = Response.getInstance();
        response.addField(Constants.DATA, this.stockDAO.findByFilter(filter));
        return response;
    }

    @Override
    public Response initializeStocks(List<CurrentStock> stocks) {
        Response response = Response.getInstance();

        stocks.forEach(stock -> {
            this.stockService.alterStock(stock);
        });

        return response;
    }

    @Override
    public Response movements(StockMovementDetailFilter filter) {
        Response response = Response.getInstance();
        response.addField(Constants.DATA, this.stockMovementDetailDAO.filter(filter));
        response.addField(Constants.COUNT, this.stockMovementDetailDAO.count(filter));
        return response;
    }

    @Override
    public Response movementEvidence(Integer movementId) {
        Response response = Response.getInstance();
        Optional<StockMovement> om = this.stockMovementDAO.findById(movementId);
        if (om.isPresent()) {
            List<String> limages = new ArrayList<>();
            List<StockMovementImage> images = om.get().getImages();
            images.forEach(image -> {
                try {
                    limages.add(ImageHelper.getb64Image(image));
                } catch (IOException ex) {
                }
            });
            response.addField(Constants.IMAGES, limages);
        }
        return response;
    }

    @Override
    public Response stockExport(CurrentStockFilter filter) {
        Response response = Response.getInstance();
        try {
            response.addField(Constants.FILE, ExcelFileExporter.exportStockB64File(this.stockDAO.findByFilter(filter)));
            return response;
        } catch (IOException ex) {
            response.setStatus(Response.RESPONSE_NOT_OK);
            response.setMessage("Ocurrio un error al generar el archivo: " + ex.getMessage());
        }

        return response;
    }

    @Override
    public Response movementsExport(StockMovementDetailFilter filter) {
        Response response = Response.getInstance();
        try {
            Optional<Stock> os = this.stockDAO.findById(filter.getEntity().getStockId());
            response.addField(Constants.FILE, ExcelFileExporter.exportStockDetailB64File(this.stockMovementDetailDAO.filter(filter), os.get()));
            return response;
        } catch (IOException ex) {
            response.setStatus(Response.RESPONSE_NOT_OK);
            response.setMessage("Ocurrio un error al generar el archivo: " + ex.getMessage());
        }

        return response;
    }

    @Override
    public Stock get(Integer productId) {
        Optional<Product> op = this.productDAO.findById(productId);
        if (op.isPresent()) {
            Optional<Stock> os = this.stockDAO.findByProduct(op.get());
            return os.isPresent() ? os.get() : null;
        }
        return null;
    }

    @Override
    @Transactional
    public Response transfer(StockTransfer transfer) {
        Response response = Response.getInstance();
        // movimiento del producto a retirar stock
        Optional<Product> ofp = this.productDAO.findById(transfer.getFromProduct());
        if (ofp.isPresent()) {
            Optional<Stock> os = this.stockDAO.findByProduct(ofp.get());
            if (os.isPresent()) {
                CurrentStock currentStock = new CurrentStock();
                currentStock.setProductId(transfer.getFromProduct());
                currentStock.setCurrentStock(os.get().getCurrentStock().subtract(transfer.getQuantity()));
                StockMovement movement = this.stockService.alterStock(currentStock, StockMovementEnum.OUTBOUND_TRANSFER);
                this.addImages(movement, transfer.getPort(), ofp.get().getShortDescription());
            } else {
                response.setStatus(Response.RESPONSE_NOT_OK);
                response.setError("El producto no cuenta con inventario");
                return response;
            }

        } else {
            response.setStatus(Response.RESPONSE_NOT_OK);
            response.setError("El producto no existe");
            return response;
        }
        // movimiento del producto a agregar stock
        ofp = this.productDAO.findById(transfer.getToProduct());
        if (ofp.isPresent()) {
            Optional<Stock> os = this.stockDAO.findByProduct(ofp.get());
            if (os.isPresent()) {
                CurrentStock currentStock = new CurrentStock();
                currentStock.setProductId(transfer.getToProduct());
                currentStock.setCurrentStock(os.get().getCurrentStock().add(transfer.getQuantity()));
                StockMovement movement = this.stockService.alterStock(currentStock, StockMovementEnum.INBOUND_TRANSFER);
                this.addImages(movement, transfer.getPort(), ofp.get().getShortDescription());
            } else {
                response.setStatus(Response.RESPONSE_NOT_OK);
                response.setError("El producto no cuenta con inventario");
                return response;
            }

        } else {
            response.setStatus(Response.RESPONSE_NOT_OK);
            response.setError("El producto no existe");
            return response;
        }
        response.setMessage("El inventario se transfirio correctamente");
        return response;
    }

    private void addImages(StockMovement movement, Port port, String description) {
        //Imagenes de la bascula seleccionada
        Iterable<Camera> cameras = this.cameraDAO.findByPort(port);
        for (Camera camera : cameras) {
            try {
                StockMovementImage stockMovementImage = new StockMovementImage();
                stockMovementImage.setName(camera.getDescription() + "-" + description + "-" + movement.getId() + ".jpg");
                stockMovementImage.setPath(path);
                stockMovementImage.setStockMovement(movement);
                CameraImage cameraImage = this.cameraService.base64ImageDigestAuthentication(camera);
                ImageHelper.saveImage(cameraImage, path, stockMovementImage.getName());
                movement.getImages().add(stockMovementImage);
            } catch (IOException ex) {
                LOGGER.error("Error al obtener la imagen", ex);
            }
        }
        this.stockMovementDAO.save(movement);
    }

}
