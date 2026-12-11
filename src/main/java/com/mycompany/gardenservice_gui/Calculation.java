package com.mycompany.gardenservice_gui;

public class Calculation implements ICalculation {

    private double price;

    // Constructor to receive the price from your GUI
    public Calculation(double price) {
        this.price = price;
    }

    @Override
    public double GetDiscount() {
        return price * 0.05; // 5% discount
    }

    @Override
    public double GetVat() {
        double discountedPrice = price - GetDiscount();
        return discountedPrice * 0.15; // 15% VAT on the discounted price
    }

    @Override
    public double GetTotal() {
        return (price - GetDiscount()) + GetVat(); // (Price - Discount) + VAT
    }

}
