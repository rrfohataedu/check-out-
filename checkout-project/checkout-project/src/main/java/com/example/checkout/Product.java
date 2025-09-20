
package com.example.checkout;

public class Product {
    private final String id;
    private final String name;
    private final Category category;
    private final double price;
    private int stock;
    private boolean active;

    public Product(String id, String name, Category category, double price, int stock, boolean active) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.active = active;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public Category getCategory() { return category; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public boolean isActive() { return active; }

    public void reduceStock(int qty) {
        if (qty < 0) throw new IllegalArgumentException("qty must be >=0");
        if (qty > stock) throw new IllegalStateException("Insufficient stock");
        this.stock -= qty;
    }
}
