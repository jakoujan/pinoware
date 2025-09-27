/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.configuration;

import com.ispc.slibrary.data.entity.Item;
import java.util.ArrayList;
import java.util.List;

public class TicketTypeItem extends Item {

    public static TicketTypeItem find(Integer type) {
        List<TicketTypeItem> l = TicketTypeItem.getTypes();
        for (TicketTypeItem t : l) {
            if (t.getId().equals(type)) {
                return t;
            }
        }

        return null;
    }

    public TicketTypeItem() {
    }

    public TicketTypeItem(int id, String description) {
        super(id, description);
    }

    public static List<TicketTypeItem> getTypes() {
        List<TicketTypeItem> l = new ArrayList<>();

        l.add(new TicketTypeItem(1, "Formato JR"));
        l.add(new TicketTypeItem(2, "ESC/POS"));
        l.add(new TicketTypeItem(3, "Texto"));

        return l;
    }

}
