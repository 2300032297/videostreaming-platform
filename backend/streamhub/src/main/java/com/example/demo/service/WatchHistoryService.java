package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.entity.Movie;
import com.example.demo.entity.WatchHistory;
import com.example.demo.repository.WatchHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class WatchHistoryService {
    
    @Autowired
    private WatchHistoryRepository watchHistoryRepository;
    
    public WatchHistory addToWatchHistory(User user, Movie movie, Double progress) {
        Optional<WatchHistory> existingHistory = watchHistoryRepository.findByUserAndMovie(user, movie);
        
        if (existingHistory.isPresent()) {
            WatchHistory history = existingHistory.get();
            history.setWatchProgress(progress);
            history.setLastWatchedAt(LocalDateTime.now());
            if (progress >= 0.9) { // 90% watched considered as completed
                history.setCompleted(true);
            }
            return watchHistoryRepository.save(history);
        } else {
            WatchHistory newHistory = new WatchHistory(user, movie);
            newHistory.setWatchProgress(progress);
            if (progress >= 0.9) {
                newHistory.setCompleted(true);
            }
            return watchHistoryRepository.save(newHistory);
        }
    }
    
    public List<WatchHistory> getWatchHistory(User user) {
        return watchHistoryRepository.findByUserOrderByLastWatchedAtDesc(user);
    }
    
    public List<WatchHistory> getContinueWatching(User user) {
        return watchHistoryRepository.findIncompleteByUser(user);
    }
    
    public List<WatchHistory> getCompletedMovies(User user) {
        return watchHistoryRepository.findCompletedByUser(user);
    }
    
    public List<WatchHistory> getRecentWatchHistory(User user, int limit) {
        return watchHistoryRepository.findRecentByUser(user, limit);
    }
    
    public WatchHistory updateWatchProgress(Long historyId, Double progress) {
        WatchHistory history = watchHistoryRepository.findById(historyId)
                .orElseThrow(() -> new RuntimeException("Watch history not found"));
        
        history.setWatchProgress(progress);
        history.setLastWatchedAt(LocalDateTime.now());
        
        if (progress >= 0.9) {
            history.setCompleted(true);
        }
        
        return watchHistoryRepository.save(history);
    }
    
    public WatchHistory rateMovie(Long historyId, Integer rating) {
        WatchHistory history = watchHistoryRepository.findById(historyId)
                .orElseThrow(() -> new RuntimeException("Watch history not found"));
        
        if (rating < 1 || rating > 5) {
            throw new RuntimeException("Rating must be between 1 and 5");
        }
        
        history.setRating(rating);
        return watchHistoryRepository.save(history);
    }
    
    public void removeFromHistory(Long historyId) {
        watchHistoryRepository.deleteById(historyId);
    }
}