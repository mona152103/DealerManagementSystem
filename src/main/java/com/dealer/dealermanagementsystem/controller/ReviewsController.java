package com.dealer.dealermanagementsystem.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dealer.dealermanagementsystem.dto.ReviewRequest;
import com.dealer.dealermanagementsystem.model.Review;
import com.dealer.dealermanagementsystem.service.ReviewService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/reviews")
public class ReviewsController {

    private final ReviewService reviewService;

    public ReviewsController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping("/add")
    public ResponseEntity<Review> addReview(@Valid @RequestBody ReviewRequest request) {
        return ResponseEntity.ok(reviewService.addReview(request));
    }

    // Reviews for login user (customer)
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Review>> getReviewsForCustomer(@PathVariable Long customerId) {
        return ResponseEntity.ok(reviewService.getReviewsForCustomer(customerId));
    }

    // Reviews for a dealer
    @GetMapping("/dealer/{dealerId}")
    public ResponseEntity<List<Review>> getReviewsForDealer(@PathVariable Long dealerId) {
        return ResponseEntity.ok(reviewService.getReviewsForDealer(dealerId));
    }
}
