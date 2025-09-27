/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.controller;

import com.ispc.goliath.configuration.TicketTypeItem;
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
import com.ispc.goliath.model.CatalogModel;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/catalogs/")
public class CatalogController {

    @Autowired
    CatalogModel catalogModel;

    @GetMapping(value = "countries")
    public Iterable<Country> countries() {
        return this.catalogModel.countries();
    }

    @GetMapping(value = "states")
    public Iterable<State> states() {
        return this.catalogModel.states();
    }

    @GetMapping(value = "categories")
    public Iterable<Category> categories() {
        return this.catalogModel.categories();
    }

    @GetMapping(value = "companies")
    public Iterable<Company> companies() {
        return this.catalogModel.companies();
    }

    @GetMapping(value = "haulers")
    public Iterable<Hauler> haulers() {
        return this.catalogModel.haulers();
    }

    @GetMapping(value = "products")
    public Iterable<Product> products(@RequestParam(name = "stockable", required = false) Boolean stockable) {
        return this.catalogModel.products(stockable);
    }

    @GetMapping(value = "vehicles")
    public Iterable<Vehicle> vehicles() {
        return this.catalogModel.vehicles();
    }

    @GetMapping(value = "vehicles/types")
    public Iterable<VehicleType> vehicleTypes() {
        return this.catalogModel.vehicleTypes();
    }

    @GetMapping(value = "printers/types")
    public List<TicketTypeItem> printerTypes() {
        return this.catalogModel.printerTypes();
    }

    @GetMapping(value = "printers")
    public List<String> printers() {
        return this.catalogModel.printers();
    }

    @GetMapping(value = "ports")
    public Iterable<Port> ports() {
        return this.catalogModel.ports();
    }

    @GetMapping(value = "weight/types")
    public Iterable<WeightType> weightTypes() {
        return this.catalogModel.weightTypes();
    }

    @GetMapping(value = "payment/methods")
    public Iterable<PaymentMethod> paymentMethods() {
        return this.catalogModel.paymentMethods();
    }

    @GetMapping(value = "forms")
    public Iterable<Form> forms() {
        return this.catalogModel.forms();
    }

    @GetMapping(value = "users")
    public Iterable<User> users() {
        return this.catalogModel.users();
    }

    @GetMapping(value = "cash/movement/types")
    public Iterable<CashMovementType> cashMovementTypes() {
        return this.catalogModel.cashMovementTypes();
    }

    @GetMapping(value = "cameras")
    public Iterable<Camera> cameras() {
        return this.catalogModel.cameras();
    }

}
