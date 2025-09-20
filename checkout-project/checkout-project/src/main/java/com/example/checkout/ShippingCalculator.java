
package com.example.checkout;

public class ShippingCalculator {
    private static final double FREE_THRESHOLD = 200.0;
    private static final double DEFAULT_SHIPPING = 20.0;
    private static final double INTERIOR_SHIPPING = 30.0;

    public double calculate(double subtotal, Region region) {
        if (subtotal >= FREE_THRESHOLD) return 0.0;
        return region == Region.INTERIOR ? INTERIOR_SHIPPING : DEFAULT_SHIPPING;
    }
}
