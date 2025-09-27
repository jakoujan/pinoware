/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.service;

import com.ispc.goliath.Constants;
import com.ispc.goliath.data.dao.ProductDAO;
import com.ispc.goliath.data.dao.StockDAO;
import com.ispc.goliath.data.dao.StockMovementDAO;
import com.ispc.goliath.data.dao.UserDAO;
import com.ispc.goliath.data.entity.Product;
import com.ispc.goliath.data.entity.Stock;
import com.ispc.goliath.data.entity.StockMovement;
import com.ispc.goliath.data.entity.Ticket;
import com.ispc.goliath.data.entity.TicketProduct;
import com.ispc.goliath.data.entity.User;
import com.ispc.goliath.data.view.CurrentStock;
import com.ispc.goliath.enums.StockMovementEnum;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Iterator;
import java.util.Optional;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class StockServiceImpl implements StockService {

    @Autowired
    StockDAO stockDAO;
    @Autowired
    StockMovementDAO stockMovementDAO;
    @Autowired
    UserDAO userDAO;
    @Autowired
    ProductDAO productDAO;

    @Override
    @Transactional
    public void alterStock(Ticket ticket) {
        if (ticket.getProducts().size() >= 1) {
            Iterator<TicketProduct> iterator = ticket.getProducts().iterator();
            while (iterator.hasNext()) {
                TicketProduct p = iterator.next();
                this.alterStockByProduct(p.getProduct(), p.getWeight(), ticket.getTransaction(), ticket);
            }
        } else {
            this.alterStockByProduct(ticket.getProduct(), ticket.getNetWeight(), ticket.getTransaction(), ticket);
        }
    }

    @Override
    public StockMovement alterStock(CurrentStock stock, StockMovementEnum movementEnum) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        Optional<User> ou = this.userDAO.findByUsername(username);
        if (ou.isPresent()) {
            Product p = this.productDAO.findById(stock.getProductId()).get();
            Optional<Stock> os = this.stockDAO.findByProduct(p);
            Stock s;
            if (os.isPresent()) {
                s = os.get();
            } else {
                s = new Stock();
                s.setCurrentStock(BigDecimal.ZERO);
                s.setProduct(p);
            }
            BigDecimal lastStock = s.getCurrentStock();
            s.setLastAdded(new Date());
            s.setCurrentStock(stock.getCurrentStock());
            this.stockDAO.save(s);
            StockMovement sm = new StockMovement();
            sm.setCurrentStock(stock.getCurrentStock());
            sm.setMovementDate(new Date());
            sm.setMovementType(movementEnum.value);
            sm.setQuantity(lastStock);
            sm.setStock(s);
            sm.setTicket(null);
            sm.setUser(ou.get());
            return this.stockMovementDAO.save(sm);
        }
        return null;
    }

    @Override
    public void alterStock(CurrentStock stock) {
        this.alterStock(stock, StockMovementEnum.ADJUST);
    }

    private void alterStockByProduct(Product product, BigDecimal netWeight, int transaction, Ticket ticket) {
        Optional<Stock> os = this.stockDAO.findByProduct(product);

        Stock stock;
        if (os.isPresent()) {
            stock = os.get();
        } else {
            stock = new Stock();
            stock.setCurrentStock(BigDecimal.ZERO);
            stock.setProduct(product);
        }
        BigDecimal current = BigDecimal.ZERO;
        if (transaction == Constants.SALE) {
            current = stock.getCurrentStock().subtract(netWeight);
        } else if (transaction == Constants.PURCHASE) {
            current = stock.getCurrentStock().add(netWeight);
        }
        Date now = new Date();
        stock.setCurrentStock(current);
        stock.setLastAdded(now);
        this.stockDAO.save(stock);
        StockMovement sm = new StockMovement();

        sm.setCurrentStock(current);
        sm.setMovementDate(now);
        sm.setMovementType(transaction);
        sm.setQuantity(netWeight);
        sm.setStock(stock);
        sm.setTicket(ticket);
        sm.setUser(ticket.getUser());
        this.stockMovementDAO.save(sm);
    }

}
