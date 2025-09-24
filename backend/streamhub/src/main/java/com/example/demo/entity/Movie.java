package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "movies")
public class Movie {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String title;
    
    private String description;
    
    @Column(name = "image_url")
    private String imageUrl;
    
    @Column(name = "video_url")
    private String videoUrl;
    
    @Column(name = "release_year")
    private Integer releaseYear;
    
    private Double rating = 0.0;
    
    @Column(name = "view_count")
    private Long viewCount = 0L;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "category")
    private MovieCategory category;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "content_type")
    private ContentType contentType = ContentType.MOVIE;
    
    @Column(name = "duration")
    private Integer duration; // Duration in minutes
    
    @Column(name = "language")
    private String language = "English";
    
    @Column(name = "subtitle_languages")
    private String subtitleLanguages;
    
    @Column(name = "quality")
    private String quality = "HD";
    
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();
    
    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<WatchHistory> watchHistory;
    
    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<UserList> userLists;
    
    // Constructors
    public Movie() {}
    
    public Movie(String title, String description, String imageUrl, String videoUrl, Integer releaseYear, Double rating, MovieCategory category) {
        this.title = title;
        this.description = description;
        this.imageUrl = imageUrl;
        this.videoUrl = videoUrl;
        this.releaseYear = releaseYear;
        this.rating = rating;
        this.category = category;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    
    public String getVideoUrl() { return videoUrl; }
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }
    
    public Integer getReleaseYear() { return releaseYear; }
    public void setReleaseYear(Integer releaseYear) { this.releaseYear = releaseYear; }
    
    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }
    
    public Long getViewCount() { return viewCount; }
    public void setViewCount(Long viewCount) { this.viewCount = viewCount; }
    
    public MovieCategory getCategory() { return category; }
    public void setCategory(MovieCategory category) { this.category = category; }
    
    public ContentType getContentType() { return contentType; }
    public void setContentType(ContentType contentType) { this.contentType = contentType; }
    
    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }
    
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    
    public String getSubtitleLanguages() { return subtitleLanguages; }
    public void setSubtitleLanguages(String subtitleLanguages) { this.subtitleLanguages = subtitleLanguages; }
    
    public String getQuality() { return quality; }
    public void setQuality(String quality) { this.quality = quality; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    public List<WatchHistory> getWatchHistory() { return watchHistory; }
    public void setWatchHistory(List<WatchHistory> watchHistory) { this.watchHistory = watchHistory; }
    
    public List<UserList> getUserLists() { return userLists; }
    public void setUserLists(List<UserList> userLists) { this.userLists = userLists; }
}