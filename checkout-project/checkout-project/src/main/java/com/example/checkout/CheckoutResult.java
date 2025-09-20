
package com.example.checkout;

public class CheckoutResult {
    public final double subtotal;
    public final double discount;
    public final double tax;
    public final double shipping;
    public final double cashback;
    public final double total;

    public CheckoutResult(double subtotal, double discount, double tax, double shipping, double cashback, double total) {
        this.subtotal = subtotal;
        this.discount = discount;
        this.tax = tax;
        this.shipping = shipping;
        this.cashback = cashback;
        this.total = total;
    }

    @Override
    public String toString() {
        return String.format("CheckoutResult{subtotal=%.2f, discount=%.2f, tax=%.2f, shipping=%.2f, cashback=%.2f, total=%.2f}", 
            subtotal, discount, tax, shipping, cashback, total);
    }
}
