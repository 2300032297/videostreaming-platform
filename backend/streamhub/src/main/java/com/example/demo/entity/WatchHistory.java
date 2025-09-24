package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "watch_history")
public class WatchHistory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id", nullable = false)
    private Movie movie;
    
    @Column(name = "watch_progress")
    private Double watchProgress = 0.0; // Percentage watched (0.0 to 1.0)
    
    @Column(name = "watch_duration")
    private Long watchDuration = 0L; // Duration in seconds
    
    @Column(name = "last_watched_at")
    private LocalDateTime lastWatchedAt = LocalDateTime.now();
    
    @Column(name = "completed")
    private Boolean completed = false;
    
    @Column(name = "rating")
    private Integer rating; // 1-5 stars
    
    // Constructors
    public WatchHistory() {}
    
    public WatchHistory(User user, Movie movie) {
        this.user = user;
        this.movie = movie;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public Movie getMovie() { return movie; }
    public void setMovie(Movie movie) { this.movie = movie; }
    
    public Double getWatchProgress() { return watchProgress; }
    public void setWatchProgress(Double watchProgress) { this.watchProgress = watchProgress; }
    
    public Long getWatchDuration() { return watchDuration; }
    public void setWatchDuration(Long watchDuration) { this.watchDuration = watchDuration; }
    
    public LocalDateTime getLastWatchedAt() { return lastWatchedAt; }
    public void setLastWatchedAt(LocalDateTime lastWatchedAt) { this.lastWatchedAt = lastWatchedAt; }
    
    public Boolean getCompleted() { return completed; }
    public void setCompleted(Boolean completed) { this.completed = completed; }
    
    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }
}

