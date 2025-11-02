package com.khafaja.rentalapp;

import java.util.ArrayList;
import java.util.List;

public class RentalService {
    private static final List<Rental> rentedCars = new ArrayList<>();
    private final MembershipService membershipService = new MembershipService();


    public double calculateTotalRevenue() {
        return rentedCars.stream()
                .filter(rental -> !rental.isActive())
                .map(rental -> calculateTotalRentCost(rental))
                .reduce(0.0, (double1, double2) -> double1 + double2);
    }

    public void startRental(int memberId, int carId, int days) {

        Member member = membershipService.getMemberById(memberId);
        Car car = (Car) Inventory.getItemsById(carId);
        Rental rental = new Rental(member, car, days);
        rentedCars.add(rental);
        car.setAvailable(false);
    }


    public void endRental(int memberId) {
        rentedCars.stream()
                .filter(rental -> rental.getMember().getId() == memberId)
                .filter(rental -> rental.isActive())
                .forEach(rental -> {
                    Car car = (Car) rental.getItem();
                    car.setAvailable(true);
                    rental.setActive(false);
                });
    }

    private double calculateTotalRentCost(Rental rental) {
        int days = rental.getDays() <= 0 ? 1 : rental.getDays();
        double dailyPrice = rental.getItem().getDailyPrice();
        String status = rental.getMember().getStatus();
        PricePolicy pricePolicy = getPricePolicy(status);
        return pricePolicy.calculatePrice(dailyPrice, days);
    }

    private PricePolicy getPricePolicy(String status) {
        return switch (status) {
            case "Standard" -> new PricePolicy.StandardPricePolicy();
            case "premium" -> new PricePolicy.PremiumPricePolicy();
            case "Student" -> new PricePolicy.StudentPricePolicy();
            default -> new PricePolicy.StandardPricePolicy();
        };
    }
}
