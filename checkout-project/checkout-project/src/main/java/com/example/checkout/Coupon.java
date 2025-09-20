
package com.example.checkout;

import java.time.LocalDate;

public class Coupon {
    private final String code;
    private final double percent;
    private final double maxDiscount;
    private final LocalDate expiresAt;

    public Coupon(String code, double percent, double maxDiscount, LocalDate expiresAt) {
        this.code = code;
        this.percent = percent;
        this.maxDiscount = maxDiscount;
        this.expiresAt = expiresAt;
    }

    public String getCode() { return code; }
    public double getPercent() { return percent; }
    public double getMaxDiscount() { return maxDiscount; }
    public LocalDate getExpiresAt() { return expiresAt; }

    public boolean isExpired() {
        if (expiresAt == null) return false;
        return LocalDate.now().isAfter(expiresAt);
    }

    public double computeDiscount(double subtotal) {
        double raw = subtotal * percent / 100.0;
        return Math.min(raw, maxDiscount);
    }
}
