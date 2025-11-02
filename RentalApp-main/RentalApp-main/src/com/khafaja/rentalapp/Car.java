package com.khafaja.rentalapp;

public class Car extends Item {
    private final String model;
    private final String fuelType;

    public Car(int id, String name, String model, String fuelType, double dailyPrice) {
        super(id, name, dailyPrice);
        this.model = model;
        this.fuelType = fuelType;
    }


    @Override
    public String toString() {
        return id + " " + name + " " + model + " " + fuelType + " " + dailyPrice;
    }
}
