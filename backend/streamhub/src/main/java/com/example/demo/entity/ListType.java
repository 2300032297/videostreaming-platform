package com.example.demo.entity;

public enum ListType {
    WATCHLIST("Watchlist"),
    FAVORITES("Favorites"),
    WATCHED("Watched"),
    DOWNLOADED("Downloaded");
    
    private final String displayName;
    
    ListType(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() { return displayName; }
}

