package com.example.demo.repository;

import com.example.demo.entity.Movie;
import com.example.demo.entity.MovieCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
    List<Movie> findByCategory(MovieCategory category);
}
