package com.example.demo.config;

import com.example.demo.entity.Movie;
import com.example.demo.entity.MovieCategory;
import com.example.demo.entity.ContentType;
import com.example.demo.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private MovieRepository movieRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Add sample movies if database is empty
        if (movieRepository.count() == 0) {
            addSampleMovies();
        }
    }
    
    private void addSampleMovies() {
        // New Releases
        Movie movie1 = new Movie("Big Buck Bunny", "A short animated film about a rabbit", "images/1.jpeg", 
                "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4", 
                2008, 4.5, MovieCategory.NEW_RELEASES);
        movie1.setContentType(ContentType.MOVIE);
        movie1.setDuration(10);
        movie1.setLanguage("English");
        movieRepository.save(movie1);
        
        Movie movie2 = new Movie("Elephants Dream", "The world's first open movie", "images/2.jpeg", 
                "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4", 
                2006, 4.2, MovieCategory.NEW_RELEASES);
        movie2.setContentType(ContentType.MOVIE);
        movie2.setDuration(11);
        movie2.setLanguage("English");
        movieRepository.save(movie2);
        
        // English Web Series
        Movie movie3 = new Movie("For Bigger Blazes", "A short film", "images/3.jpg", 
                "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4", 
                2015, 3.8, MovieCategory.ENGLISH_WEB_SERIES);
        movie3.setContentType(ContentType.WEB_SERIES);
        movie3.setDuration(15);
        movie3.setLanguage("English");
        movieRepository.save(movie3);
        
        Movie movie4 = new Movie("For Bigger Escapes", "An adventure short", "images/4.jpg", 
                "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerEscapes.mp4", 
                2015, 4.0, MovieCategory.ENGLISH_WEB_SERIES);
        movie4.setContentType(ContentType.WEB_SERIES);
        movie4.setDuration(15);
        movie4.setLanguage("English");
        movieRepository.save(movie4);
        
        // Telugu Films
        Movie movie5 = new Movie("For Bigger Fun", "A comedy short", "images/5.jpg", 
                "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerFun.mp4", 
                2015, 3.9, MovieCategory.TELUGU_FILMS);
        movie5.setContentType(ContentType.MOVIE);
        movie5.setDuration(15);
        movie5.setLanguage("Telugu");
        movieRepository.save(movie5);
        
        Movie movie6 = new Movie("For Bigger Joyrides", "An action short", "images/6.jpg", 
                "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerJoyrides.mp4", 
                2015, 4.1, MovieCategory.TELUGU_FILMS);
        movie6.setContentType(ContentType.MOVIE);
        movie6.setDuration(15);
        movie6.setLanguage("Telugu");
        movieRepository.save(movie6);
        
        // Telugu Web Series
        Movie movie7 = new Movie("For Bigger Meltdowns", "A drama short", "images/7.jpg", 
                "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerMeltdowns.mp4", 
                2015, 3.7, MovieCategory.TELUGU_WEB_SERIES);
        movie7.setContentType(ContentType.WEB_SERIES);
        movie7.setDuration(15);
        movie7.setLanguage("Telugu");
        movieRepository.save(movie7);
        
        Movie movie8 = new Movie("Sintel", "A fantasy short film", "images/8.jpg", 
                "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4", 
                2010, 4.3, MovieCategory.TELUGU_WEB_SERIES);
        movie8.setContentType(ContentType.WEB_SERIES);
        movie8.setDuration(15);
        movie8.setLanguage("Telugu");
        movieRepository.save(movie8);
        
        // Chinese Series
        Movie movie9 = new Movie("Subaru Outback", "A documentary", "images/9.jpg", 
                "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/SubaruOutbackOnStreetAndDirt.mp4", 
                2015, 3.5, MovieCategory.CHINESE_SERIES);
        movie9.setContentType(ContentType.TV_SERIES);
        movie9.setDuration(15);
        movie9.setLanguage("Chinese");
        movie9.setSubtitleLanguages("English");
        movieRepository.save(movie9);
        
        Movie movie10 = new Movie("Tears of Steel", "A sci-fi short", "images/10.jpg", 
                "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/TearsOfSteel.mp4", 
                2012, 4.4, MovieCategory.CHINESE_SERIES);
        movie10.setContentType(ContentType.TV_SERIES);
        movie10.setDuration(15);
        movie10.setLanguage("Chinese");
        movie10.setSubtitleLanguages("English");
        movieRepository.save(movie10);
        
        // Horror Movies
        Movie movie11 = new Movie("Volkswagen GTI Review", "A horror short", "images/11.jpg", 
                "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/VolkswagenGTIReview.mp4", 
                2015, 3.6, MovieCategory.HORROR_MOVIES);
        movie11.setContentType(ContentType.MOVIE);
        movie11.setDuration(15);
        movie11.setLanguage("English");
        movieRepository.save(movie11);
        
        Movie movie12 = new Movie("We Are Going On Bullrun", "A horror series", "images/12.jpg", 
                "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/WeAreGoingOnBullrun.mp4", 
                2015, 3.4, MovieCategory.HORROR_MOVIES);
        movie12.setContentType(ContentType.WEB_SERIES);
        movie12.setDuration(15);
        movie12.setLanguage("English");
        movieRepository.save(movie12);
        
        // Anime
        Movie movie13 = new Movie("What Car Can You Get", "An anime short", "images/13.jpg", 
                "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/WhatCarCanYouGetForAGrand.mp4", 
                2015, 4.0, MovieCategory.ANIME);
        movie13.setContentType(ContentType.ANIME);
        movie13.setDuration(15);
        movie13.setLanguage("Japanese");
        movie13.setSubtitleLanguages("English");
        movieRepository.save(movie13);
        
        System.out.println("✅ Sample movies with video URLs loaded successfully!");
    }
}











