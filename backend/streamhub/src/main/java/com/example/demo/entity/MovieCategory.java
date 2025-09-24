package com.example.demo.entity;

public enum MovieCategory {
    NEW_RELEASES("New Releases"),
    ENGLISH_WEB_SERIES("English Web Series"),
    TELUGU_FILMS("Telugu Films"),
    TELUGU_WEB_SERIES("Telugu Web Series"),
    CHINESE_SERIES("Chinese Series"),
    HORROR_MOVIES("Horror Movies"),
    ANIME("Anime"),
    ACTION("Action"),
    COMEDY("Comedy"),
    DRAMA("Drama"),
    THRILLER("Thriller"),
    ROMANCE("Romance"),
    SCI_FI("Sci-Fi"),
    FANTASY("Fantasy"),
    DOCUMENTARY("Documentary");
    
    private final String displayName;
    
    MovieCategory(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() { return displayName; }
}

