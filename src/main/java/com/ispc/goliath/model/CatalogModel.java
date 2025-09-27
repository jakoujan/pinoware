/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.model;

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
import java.util.List;

/**
 *
 * @author edgar
 */
public interface CatalogModel {

    public Iterable<Country> countries();

    public Iterable<State> states();

    public Iterable<Category> categories();

    public Iterable<Company> companies();

    public Iterable<Hauler> haulers();

    public Iterable<Product> products(Boolean stockable);

    public Iterable<Vehicle> vehicles();

    public Iterable<VehicleType> vehicleTypes();

    public List<TicketTypeItem> printerTypes();

    public List<String> printers();

    public Iterable<Port> ports();

    public Iterable<WeightType> weightTypes();

    public Iterable<PaymentMethod> paymentMethods();

    public Iterable<Form> forms();

    public Iterable<User> users();

    public Iterable<CashMovementType> cashMovementTypes();

    public Iterable<Camera> cameras();

}
