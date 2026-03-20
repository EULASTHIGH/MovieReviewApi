package com.deepjyoti.moviereviewapi;

public class MovieNotFoundException extends RuntimeException {
    public MovieNotFoundException(Integer id) {
        super("Movie with id " + id + " Doesn't exist");
    }
}
