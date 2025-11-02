package com.khafaja.rentalapp;

import java.util.List;

public final class Inventory {
    private static final List<Item> items = List.of(
            new Car(1, "Toyota", "Corolla", "Hybrid", 350),
            new Car(2, "Volvo", "v60", "Bensin", 500),
            new Car(3, "Tesla", "Model 3", "El", 650),
            new Car(4, "Mercedes", "G-Class", "Bensin", 1000),
            new Car(5, "Audi", "RS6", "Disel", 1350),
            new Car(6, "BMW", "M5", "Disel", 2000),
            new Car(7, "Ferrari", "SF90", "Bensin", 5000)
    );

    private Inventory() {
    }

    public static List<Item> getAllItems() {
        return items;
    }

    public static Item getItemsById(int id) {
        return items.stream()
                .filter(item -> item.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
