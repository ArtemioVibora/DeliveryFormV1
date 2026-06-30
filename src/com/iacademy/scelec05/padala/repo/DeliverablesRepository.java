package com.iacademy.scelec05.padala.repo;

import com.iacademy.scelec05.padala.domain.Delivery;

import java.util.ArrayList;
import java.util.List;

// Will use List here -- but the cons in using List is that is that ir relies on volatile memory
// rather than non volatile.

// Though not needed yet -- in Machine Problem 7, a list will rendered within a Tisch or table.
public class DeliverablesRepository {

    private List<Delivery> deliveryList = new ArrayList<>();

    public List<Delivery> getDeliveryList() {
        return this.deliveryList; // put this keyword to avoid null pointer exception
    }

    public void save(Delivery delivery){
        this.deliveryList.add(delivery); // add stuff to the list
    }
}
