package com.deepjyoti.moviereviewapi;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    public final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public Movie addMovie(Movie movie){
        return movieRepository.save(movie);
    }

    public List<Movie> getAllMovies(){
        return movieRepository.findAll();
    }

}