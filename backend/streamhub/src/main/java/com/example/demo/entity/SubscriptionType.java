package com.example.demo.entity;

public enum SubscriptionType {
    BASIC("Basic", 9.99, 1, "HD", "Basic Library"),
    STANDARD("Standard", 15.99, 2, "Full HD", "Full Library"),
    PREMIUM("Premium", 19.99, 4, "4K Ultra HD", "Premium + Exclusive");
    
    private final String name;
    private final double price;
    private final int maxDevices;
    private final String quality;
    private final String contentAccess;
    
    SubscriptionType(String name, double price, int maxDevices, String quality, String contentAccess) {
        this.name = name;
        this.price = price;
        this.maxDevices = maxDevices;
        this.quality = quality;
        this.contentAccess = contentAccess;
    }
    
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getMaxDevices() { return maxDevices; }
    public String getQuality() { return quality; }
    public String getContentAccess() { return contentAccess; }
}

