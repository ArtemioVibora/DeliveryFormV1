package com.iacademy.scelec05.padala.domain;

import java.util.UUID;

// Delivarbles class
public class Delivery {
    private final String id; // will use UUID here because I need the random function of UUID
    private final String pickUpAddress;
    private final String dropOffAddress;
    private final VEHICLE vehicle; // Stored this in an enum because that is what sir would have done hahaha
                            // Nah jk, its one of the ways this could be done


    public Delivery(String pickUpAddress, String dropOffAddress, int weight) {
        this.id = UUID.randomUUID().toString();
        this.pickUpAddress = pickUpAddress;
        this.dropOffAddress = dropOffAddress;
        this.vehicle = determineVehicle(weight);
    }

    public String getId(){
        return id;
    }

    public String getPickUpAddress() {
        return pickUpAddress;
    }

    public String getDropOffAddress() {
        return dropOffAddress;
    }

    public VEHICLE getVehicle() {
        return vehicle;
    }

    public VEHICLE determineVehicle(int weight) {
        if (weight <= 20) {
            return VEHICLE.Motorcycle;
        }
        else if (weight <= 200) {
            return VEHICLE.Car;
        }
        return VEHICLE.Truck;
    }

}
