/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

import com.ispc.goliath.configuration.TicketTypeItem;
import com.ispc.goliath.data.dao.CameraDAO;
import com.ispc.goliath.data.dao.CashMovementTypeDAO;
import com.ispc.goliath.data.dao.CategoryDAO;
import com.ispc.goliath.data.dao.CompanyDAO;
import com.ispc.goliath.data.dao.CountryDAO;
import com.ispc.goliath.data.dao.FormDAO;
import com.ispc.goliath.data.dao.HaulerDAO;
import com.ispc.goliath.data.dao.PaymentMethodDAO;
import com.ispc.goliath.data.dao.PortDAO;
import com.ispc.goliath.data.dao.ProductDAO;
import com.ispc.goliath.data.dao.StateDAO;
import com.ispc.goliath.data.dao.UserDAO;
import com.ispc.goliath.data.dao.VehicleDAO;
import com.ispc.goliath.data.dao.VehicleTypeDAO;
import com.ispc.goliath.data.dao.WeightTypeDAO;
import com.ispc.goliath.data.entity.Camera;
import com.ispc.goliath.data.entity.CashMovementType;
import com.ispc.goliath.data.entity.Category;
import com.ispc.goliath.data.entity.Company;
import com.ispc.goliath.data.entity.Country;
import com.ispc.goliath.data.entity.Form;
import com.ispc.goliath.data.entity.Hauler;
import com.ispc.goliath.data.entity.PaymentMethod;
import com.ispc.goliath.data.entity.Port;
import com.ispc.goliath.data.entity.Product;
import com.ispc.goliath.data.entity.State;
import com.ispc.goliath.data.entity.User;
import com.ispc.goliath.data.entity.Vehicle;
import com.ispc.goliath.data.entity.VehicleType;
import com.ispc.goliath.data.entity.WeightType;
import java.util.ArrayList;
import java.util.List;
import javax.print.PrintService;
import javax.print.PrintServiceLookup;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CatalogModelImpl implements CatalogModel {

    @Autowired
    CashMovementTypeDAO cashMovementTypeDAO;

    @Autowired
    CountryDAO countryDAO;

    @Autowired
    StateDAO stateDAO;

    @Autowired
    CameraDAO cameraDAO;

    @Autowired
    CategoryDAO categoryDAO;

    @Autowired
    CompanyDAO companyDAO;

    @Autowired
    HaulerDAO haulerDAO;

    @Autowired
    ProductDAO productDAO;

    @Autowired
    VehicleDAO vehicleDAO;

    @Autowired
    VehicleTypeDAO vehicleTypeDAO;

    @Autowired
    PortDAO portDAO;

    @Autowired
    PaymentMethodDAO paymentMethodDAO;

    @Autowired
    FormDAO formDAO;

    @Autowired
    WeightTypeDAO weightTypeDAO;

    @Autowired
    UserDAO userDAO;

    @Override
    public Iterable<Country> countries() {
        return this.countryDAO.findAll();
    }

    @Override
    public Iterable<State> states() {
        return this.stateDAO.findAll();
    }

    @Override
    public Iterable<Category> categories() {
        return this.categoryDAO.findByActive(Boolean.TRUE);
    }

    @Override
    public Iterable<Company> companies() {
        return this.companyDAO.findByActive(Boolean.TRUE);
    }

    @Override
    public Iterable<Hauler> haulers() {
        return this.haulerDAO.findByActive(Boolean.TRUE);
    }

    @Override
    public Iterable<Product> products(Boolean stockable) {
        if (stockable != null) {
            return this.productDAO.findByActiveAndEditable(Boolean.TRUE, Boolean.TRUE);
        }
        return this.productDAO.findByActive(Boolean.TRUE);
    }

    @Override
    public Iterable<Vehicle> vehicles() {
        return this.vehicleDAO.findByActive(Boolean.TRUE);
    }

    @Override
    public Iterable<VehicleType> vehicleTypes() {
        return this.vehicleTypeDAO.findByActive(Boolean.TRUE);
    }

    @Override
    public List<TicketTypeItem> printerTypes() {
        return TicketTypeItem.getTypes();
    }

    @Override
    public List<String> printers() {
        List<String> printers = new ArrayList<>();
        PrintService[] printServices = PrintServiceLookup.lookupPrintServices(null, null);
        for (PrintService printer : printServices) {
            printers.add(printer.getName());
        }
        printers.add("Serial");
        return printers;
    }

    @Override
    public Iterable<Port> ports() {
        return this.portDAO.findByActive(Boolean.TRUE);
    }

    @Override
    public Iterable<WeightType> weightTypes() {
        return this.weightTypeDAO.findAll();
    }

    @Override
    public Iterable<PaymentMethod> paymentMethods() {
        return this.paymentMethodDAO.findByActive(Boolean.TRUE);
    }

    @Override
    public Iterable<Form> forms() {
        return this.formDAO.findByActive(Boolean.TRUE);
    }

    @Override
    public Iterable<User> users() {
        return this.userDAO.findByActive(Boolean.TRUE);
    }

    @Override
    public Iterable<CashMovementType> cashMovementTypes() {
        return this.cashMovementTypeDAO.findAll();
    }

    @Override
    public Iterable<Camera> cameras() {
        return this.cameraDAO.findAll();
    }

}
