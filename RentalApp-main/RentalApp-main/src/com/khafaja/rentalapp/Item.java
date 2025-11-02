package com.khafaja.rentalapp;

public abstract class Item {
    protected int id;
    protected String name;
    protected double dailyPrice;
    protected boolean available;

    public Item(int id, String name, double dailyPrice) {
        this.id = id;
        this.name = name;
        this.dailyPrice = dailyPrice;
        this.available = true;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public double getDailyPrice() {
        return dailyPrice;
    }

    @Override
    public String toString() {
        return "item{" + "id=" + id +
                ", name=" + name +
                ", available=" + available +
                ", dailyPrice=" + dailyPrice + '}';
    }
}

