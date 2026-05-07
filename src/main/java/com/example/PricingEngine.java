package com.example;

import java.util.List;

public class PricingEngine {
    
    public double calculate(List<OrderItem> items, CustomerType customerType, DiscountCode discountCode) {
        double subtotal = items.stream()
            .mapToDouble(OrderItem::getSubtotal)
            .sum();
        
        double discount = calculateDiscount(subtotal, customerType, discountCode);
        double tax = (subtotal - discount) * 0.15;
        
        return subtotal - discount + tax;
    }
    
    private double calculateDiscount(double subtotal, CustomerType customerType, DiscountCode discountCode) {
        if (customerType == CustomerType.VIP) {
            switch (discountCode) {
                case SAVE10: return subtotal * 0.10;
                case SAVE20: return subtotal * 0.20;
                default: return subtotal * 0.05;
            }
        } else {
            switch (discountCode) {
                case SAVE10: return subtotal * 0.05;
                case SAVE20: return subtotal * 0.10;
                default: return 0;
            }
        }
    }
    
    public static void main(String[] args) {
        PricingEngine engine = new PricingEngine();
        List<OrderItem> items = List.of(
            new OrderItem(200, 2),
            new OrderItem(50, 1)
        );
        double result = engine.calculate(items, CustomerType.VIP, DiscountCode.SAVE20);
        System.out.println("Final price: " + result);
    }
}