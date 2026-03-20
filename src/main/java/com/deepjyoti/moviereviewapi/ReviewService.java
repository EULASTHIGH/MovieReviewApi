package com.deepjyoti.moviereviewapi;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final MovieRepository movieRepository;

    public ReviewService(ReviewRepository reviewRepository,MovieRepository movieRepository) {
        this.reviewRepository = reviewRepository;
        this.movieRepository = movieRepository;
    }

    public List<Review> getAllReviews(){return reviewRepository.findAll();}

    public Review addReview(Integer movieId, Review review){
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(()-> new RuntimeException("movie not found"));
        review.setMovie(movie);
        return reviewRepository.save(review);
    }

    public List<Review> getReviewsByMovies(Integer movieId){
        return reviewRepository.findByMovieId(movieId);
    }

    public Review getMoviesById(Integer id){
        return reviewRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("review not found"));
    }
}
