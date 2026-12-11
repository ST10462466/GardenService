package com.mycompany.gardenservice_gui;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculationTests {

    @Test
    public void GetDiscount_WithvalidData_ReturnsCorrectValue() {

        // Create object
        Calculation calc = new Calculation(1000.00);
        double expectedDiscount = 50.00; // 5% of 1000.00

        // Call method
        double actualDiscount = calc.GetDiscount();

        // Check expected result against actual result
        assertEquals(expectedDiscount, actualDiscount);
    }

    @Test
    public void GetTotal_WithvalidData_ReturnsCorrectvalue() {

        // Create object
        Calculation calc = new Calculation(1000.00);
        double expectedTotal = 1092.50;

        // Call method
        double actualTotal = calc.GetTotal();

        // Check expected result against actual result
        assertEquals(expectedTotal, actualTotal, 0.01);
    }
}
