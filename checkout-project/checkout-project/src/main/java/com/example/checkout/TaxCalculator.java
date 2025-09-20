
package com.example.checkout;

public class TaxCalculator {
    private static final double ICMS_RATE = 0.18;

    public double computeTax(double taxableBase) {
        return taxableBase * ICMS_RATE;
    }
}
