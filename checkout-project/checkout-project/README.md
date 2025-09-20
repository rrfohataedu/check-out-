
# Checkout Project

Java Maven project that implements the checkout rules requested:
- Coupon percent + cap + expiration
- ICMS 18% for electronics
- Shipping rules (free ≥ R$200, else R$20 or R$30 for interior)
- Cashback 1% of subtotal if no coupon
- Validations: inactive products not allowed, stock must be sufficient, total >= R$10
- Unit tests included (JUnit 5)

Build & test:
- Requires Java 17 and Maven.
- From project root: `mvn test` to run unit tests.
