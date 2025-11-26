package com.dealer.dealermanagementsystem.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.dealer.dealermanagementsystem.dao.CustomerRepository;
import com.dealer.dealermanagementsystem.dao.DealerRepository;
import com.dealer.dealermanagementsystem.dao.ReviewRepository;
import com.dealer.dealermanagementsystem.dto.ReviewRequest;
import com.dealer.dealermanagementsystem.exception.ResourceNotFoundException;
import com.dealer.dealermanagementsystem.model.Customer;
import com.dealer.dealermanagementsystem.model.Dealer;
import com.dealer.dealermanagementsystem.model.Review;

import jakarta.transaction.Transactional;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final DealerRepository dealerRepository;
    private final CustomerRepository customerRepository;

    public ReviewService(ReviewRepository reviewRepository,
                         DealerRepository dealerRepository,
                         CustomerRepository customerRepository) {
        this.reviewRepository = reviewRepository;
        this.dealerRepository = dealerRepository;
        this.customerRepository = customerRepository;
    }

    @Transactional
    public Review addReview(ReviewRequest request) {
        Dealer dealer = dealerRepository.findById(request.getDealerId())
                .orElseThrow(() -> new ResourceNotFoundException("Dealer not found"));

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        Review review = new Review();
        review.setDealer(dealer);
        review.setCustomer(customer);
        review.setRating(request.getRating());
        review.setComment(request.getComment());
        review.setCreatedAt(LocalDateTime.now());
        Review saved = reviewRepository.save(review);

        recalculateDealerRating(dealer);

        return saved;
    }

    public List<Review> getReviewsForCustomer(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
        return reviewRepository.findByCustomer(customer);
    }

    public List<Review> getReviewsForDealer(Long dealerId) {
        Dealer dealer = dealerRepository.findById(dealerId)
                .orElseThrow(() -> new ResourceNotFoundException("Dealer not found"));
        return reviewRepository.findByDealer(dealer);
    }

    private void recalculateDealerRating(Dealer dealer) {
        List<Review> reviews = reviewRepository.findByDealer(dealer);
        if (reviews.isEmpty()) {
            dealer.setAverageRating(null);
            dealer.setTotalRatings(0);
        } else {
            int sum = reviews.stream().mapToInt(Review::getRating).sum();
            int count = reviews.size();
            double avg = (double) sum / count;
            dealer.setAverageRating(BigDecimal.valueOf(avg));
            dealer.setTotalRatings(count);

            // Auto-block if rating < 2
            if (avg < 2.0) {
                dealer.setBlocked(true);
            }
        }
        dealerRepository.save(dealer);
    }
}
