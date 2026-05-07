package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class PricingEngineTest {
    
    private PricingEngine engine;
    
    @BeforeEach
    void setUp() {
        engine = new PricingEngine();
    }
    
    @Test
    void testVipWithSave20() {
        List<OrderItem> items = List.of(
            new OrderItem(200, 2),
            new OrderItem(50, 1)
        );
        double result = engine.calculate(items, CustomerType.VIP, DiscountCode.SAVE20);
        assertEquals(414.0, result, 0.01);
    }
    
    @Test
    void testRegularWithSave10() {
        List<OrderItem> items = List.of(new OrderItem(100, 1));
        double result = engine.calculate(items, CustomerType.REGULAR, DiscountCode.SAVE10);
        assertEquals(109.25, result, 0.01);
    }
    
    @Test
    void testVipWithNoDiscount() {
        List<OrderItem> items = List.of(new OrderItem(100, 1));
        double result = engine.calculate(items, CustomerType.VIP, DiscountCode.NONE);
        assertEquals(109.25, result, 0.01);
    }
}