package com.example.demo.entity;

public enum ContentType {
    MOVIE("Movie"),
    TV_SERIES("TV Series"),
    WEB_SERIES("Web Series"),
    DOCUMENTARY("Documentary"),
    ANIME("Anime"),
    SHORT_FILM("Short Film");
    
    private final String displayName;
    
    ContentType(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() { return displayName; }
}

