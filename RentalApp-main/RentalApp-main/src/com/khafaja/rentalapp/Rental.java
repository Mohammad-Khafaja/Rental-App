package com.khafaja.rentalapp;

public class Rental {
    private Member member;
    private Item item;
    private int days;
    private double totalCost;
    private boolean active;

    public Rental(Member member, Item item, int days) {
        this.member = member;
        this.item = item;
        this.days = days;
        this.active = true;
    }


    public Member getMember() {
        return member;
    }

    public Item getItem() {
        return item;
    }

    public int getDays() {
        return days;
    }

    public boolean isActive() {
        return active;
    }
    public void setActive(boolean active){
        this.active = active;
    }

    public double getTotalCost() {
        return totalCost;
    }


    @Override
    public String toString() {
        return ", Member " + member.getName() +
                ", Item " + item.getName() +
                ", Total Cost; " + totalCost + " kr " +
                ", Active " + active;
    }
}
