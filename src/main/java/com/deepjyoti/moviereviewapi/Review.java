package com.deepjyoti.moviereviewapi;

import jakarta.persistence.*;

@Entity
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String content;

    private Float rating;

    @ManyToOne
    @JoinColumn(name = "movie_id")
    private Movie movie;

    public Integer getId() {
        return id;
    }
    public String getContent() {
        return content;
    }
    public Float getRating() {
        return rating;
    }
    public Movie getMovie() {
        return movie;
    }

    public void setId(Integer id) {
        this.id = id;
    }
    public void setContent(String content) {
        this.content = content;
    }
    public void setRating(Float rating) {
        this.rating = rating;
    }
    public void setMovie(Movie movie) {
        this.movie = movie;
    }
}
