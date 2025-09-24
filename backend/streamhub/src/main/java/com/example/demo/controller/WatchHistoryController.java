package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.entity.Movie;
import com.example.demo.entity.WatchHistory;
import com.example.demo.service.WatchHistoryService;
import com.example.demo.service.UserService;
import com.example.demo.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/watch-history")
@CrossOrigin(origins = "*")
public class WatchHistoryController {

    @Autowired
    private WatchHistoryService watchHistoryService;

    @Autowired
    private UserService userService;

    @Autowired
    private MovieService movieService;

    // Add to Watch History
    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addToWatchHistory(@RequestBody Map<String, Object> requestData) {
        Map<String, Object> response = new HashMap<>();
        try {
            Long userId = Long.valueOf(requestData.get("userId").toString());
            Long movieId = Long.valueOf(requestData.get("movieId").toString());
            Double progress = Double.valueOf(requestData.get("progress").toString());

            User user = userService.getUserById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            Movie movie = movieService.getMovieById(movieId)
                    .orElseThrow(() -> new RuntimeException("Movie not found"));

            WatchHistory watchHistory = watchHistoryService.addToWatchHistory(user, movie, progress);

            response.put("success", true);
            response.put("message", "Added to watch history");
            response.put("watchHistory", watchHistory);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    // Get full watch history of a user
    @GetMapping("/user/{userId}")
    public ResponseEntity<Map<String, Object>> getWatchHistory(@PathVariable Long userId) {
        Map<String, Object> response = new HashMap<>();
        try {
            User user = userService.getUserById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            List<WatchHistory> watchHistory = watchHistoryService.getWatchHistory(user);

            response.put("success", true);
            response.put("watchHistory", watchHistory);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    // Continue watching list
    @GetMapping("/user/{userId}/continue")
    public ResponseEntity<Map<String, Object>> getContinueWatching(@PathVariable Long userId) {
        Map<String, Object> response = new HashMap<>();
        try {
            User user = userService.getUserById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            List<WatchHistory> continueWatching = watchHistoryService.getContinueWatching(user);

            response.put("success", true);
            response.put("continueWatching", continueWatching);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    // Completed movies
    @GetMapping("/user/{userId}/completed")
    public ResponseEntity<Map<String, Object>> getCompletedMovies(@PathVariable Long userId) {
        Map<String, Object> response = new HashMap<>();
        try {
            User user = userService.getUserById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            List<WatchHistory> completedMovies = watchHistoryService.getCompletedMovies(user);

            response.put("success", true);
            response.put("completedMovies", completedMovies);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    // Recent watch history
    @GetMapping("/user/{userId}/recent")
    public ResponseEntity<Map<String, Object>> getRecentWatchHistory(@PathVariable Long userId,
                                                                     @RequestParam(defaultValue = "10") int limit) {
        Map<String, Object> response = new HashMap<>();
        try {
            User user = userService.getUserById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            List<WatchHistory> recentHistory = watchHistoryService.getRecentWatchHistory(user, limit);

            response.put("success", true);
            response.put("recentHistory", recentHistory);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    // Update progress
    @PutMapping("/{historyId}/progress")
    public ResponseEntity<Map<String, Object>> updateWatchProgress(@PathVariable Long historyId,
                                                                   @RequestBody Map<String, Double> requestData) {
        Map<String, Object> response = new HashMap<>();
        try {
            Double progress = requestData.get("progress");
            WatchHistory watchHistory = watchHistoryService.updateWatchProgress(historyId, progress);

            response.put("success", true);
            response.put("message", "Watch progress updated");
            response.put("watchHistory", watchHistory);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    // Rate movie
    @PutMapping("/{historyId}/rate")
    public ResponseEntity<Map<String, Object>> rateMovie(@PathVariable Long historyId,
                                                         @RequestBody Map<String, Integer> requestData) {
        Map<String, Object> response = new HashMap<>();
        try {
            Integer rating = requestData.get("rating");
            WatchHistory watchHistory = watchHistoryService.rateMovie(historyId, rating);

            response.put("success", true);
            response.put("message", "Movie rated successfully");
            response.put("watchHistory", watchHistory);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    // Remove from history
    @DeleteMapping("/{historyId}")
    public ResponseEntity<Map<String, Object>> removeFromHistory(@PathVariable Long historyId) {
        Map<String, Object> response = new HashMap<>();
        try {
            watchHistoryService.removeFromHistory(historyId);
            response.put("success", true);
            response.put("message", "Removed from watch history");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
