
package com.example.checkout;

import java.util.List;
import java.time.LocalDate;

public class CheckoutService {

    private final ShippingCalculator shippingCalculator = new ShippingCalculator();
    private final TaxCalculator taxCalculator = new TaxCalculator();

    public CheckoutResult checkout(List<OrderItem> items, Region region, Coupon coupon) {
        validateItems(items);

        double subtotal = items.stream().mapToDouble(OrderItem::getTotal).sum();

        double discount = 0.0;
        boolean couponApplied = false;
        if (coupon != null && !coupon.isExpired()) {
            discount = coupon.computeDiscount(subtotal);
            couponApplied = discount > 0.0;
        }

        double taxableBase = items.stream()
            .filter(i -> i.getProduct().getCategory() == Category.ELETRONICO)
            .mapToDouble(OrderItem::getTotal).sum();

        double taxableDiscountShare = 0.0;
        if (subtotal > 0 && discount > 0) {
            taxableDiscountShare = discount * (taxableBase / subtotal);
        }
        double taxableAfterDiscount = Math.max(0.0, taxableBase - taxableDiscountShare);
        double tax = taxCalculator.computeTax(taxableAfterDiscount);

        double shipping = shippingCalculator.calculate(subtotal - discount, region);

        double cashback = (!couponApplied) ? round2(subtotal * 0.01) : 0.0;

        double total = round2(subtotal - discount + tax + shipping);

        if (total < 10.0) {
            throw new CheckoutException("Total final must be >= R$ 10.00. Computed: " + total);
        }

        items.forEach(i -> i.getProduct().reduceStock(i.getQuantity()));

        return new CheckoutResult(round2(subtotal), round2(discount), round2(tax), round2(shipping), cashback, total);
    }

    private void validateItems(List<OrderItem> items) {
        if (items == null || items.isEmpty()) throw new CheckoutException("Order must have at least one item");
        for (OrderItem i : items) {
            if (!i.getProduct().isActive()) throw new CheckoutException("Product " + i.getProduct().getName() + " is inactive");
            if (i.getQuantity() <= 0) throw new CheckoutException("Quantity must be >= 1 for product " + i.getProduct().getName());
            if (i.getQuantity() > i.getProduct().getStock()) throw new CheckoutException("Insufficient stock for product " + i.getProduct().getName());
        }
    }

    private double round2(double v) {
        return Math.round(v * 100.0) / 100.0;
    }
}
