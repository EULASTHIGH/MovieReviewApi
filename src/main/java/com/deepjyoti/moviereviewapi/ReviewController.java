package com.deepjyoti.moviereviewapi;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/review")
public class ReviewController {
    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }
    @GetMapping
    public List<Review> getAllReviews(){return reviewService.getAllReviews();}

    @GetMapping("/movie/{movieId}")
    public List<Review> getReviewsByMovies(@PathVariable Integer movieId){
        return reviewService.getReviewsByMovies(movieId);
    }

    @PostMapping("movie/{movieId}")
    public ResponseEntity<Review> addReview(@PathVariable Integer movieId,
                                            @RequestBody Review review) {
        Review reviews = reviewService.addReview(movieId, review);
        return ResponseEntity.status(201).body(reviews);
    }

    @GetMapping("{id}")
    public Review getReviewById(@PathVariable Integer id){
        return reviewService.getMoviesById(id);
    }

}
