package com.example.demo.repository;

import com.example.demo.entity.User;
import com.example.demo.entity.WatchHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WatchHistoryRepository extends JpaRepository<WatchHistory, Long> {
    
    List<WatchHistory> findByUserOrderByLastWatchedAtDesc(User user);
    
    Optional<WatchHistory> findByUserAndMovie(User user, com.example.demo.entity.Movie movie);
    
    @Query("SELECT wh FROM WatchHistory wh WHERE wh.user = :user AND wh.completed = false ORDER BY wh.lastWatchedAt DESC")
    List<WatchHistory> findIncompleteByUser(@Param("user") User user);
    
    @Query("SELECT wh FROM WatchHistory wh WHERE wh.user = :user AND wh.completed = true ORDER BY wh.lastWatchedAt DESC")
    List<WatchHistory> findCompletedByUser(@Param("user") User user);
    
    @Query("SELECT wh FROM WatchHistory wh WHERE wh.user = :user ORDER BY wh.lastWatchedAt DESC LIMIT :limit")
    List<WatchHistory> findRecentByUser(@Param("user") User user, @Param("limit") int limit);
}