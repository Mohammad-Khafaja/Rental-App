package com.khafaja.rentalapp;

public sealed interface PricePolicy permits PricePolicy.StandardPricePolicy, PricePolicy.StudentPricePolicy, PricePolicy.PremiumPricePolicy {
    double calculatePrice(double dailyPrice, int days);

    final class StandardPricePolicy implements PricePolicy {
        public double calculatePrice(double dailyRate, int days) {
            return dailyRate * days;
        }
    }

    final class StudentPricePolicy implements PricePolicy {
        public double calculatePrice(double dailyRate, int days) {
            return dailyRate * days * 0.8; // 20% rabatt
        }
    }

    final class PremiumPricePolicy implements PricePolicy {
        public double calculatePrice(double dailyRate, int days) {
            return dailyRate * days * 0.9; // 10% rabatt
        }
    }
}

