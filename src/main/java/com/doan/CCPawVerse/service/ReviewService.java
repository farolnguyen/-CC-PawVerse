package com.doan.CCPawVerse.service;

import com.doan.CCPawVerse.dto.ReviewDTO;
import com.doan.CCPawVerse.dto.ReviewRequest;
import com.doan.CCPawVerse.entity.Product;
import com.doan.CCPawVerse.entity.Review;
import com.doan.CCPawVerse.entity.User;
import com.doan.CCPawVerse.exception.ResourceNotFoundException;
import com.doan.CCPawVerse.repository.ProductRepository;
import com.doan.CCPawVerse.repository.ReviewRepository;
import com.doan.CCPawVerse.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    public List<ReviewDTO> getReviewsByProductId(Long productId) {
        return reviewRepository.findByProductIdOrderByCreatedAtDesc(productId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ReviewDTO createReview(Long userId, Long productId, ReviewRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        Review review = new Review();
        review.setUser(user);
        review.setProduct(product);
        review.setRating(request.getRating());
        review.setComment(request.getComment());

        Review savedReview = reviewRepository.save(review);

        // Update product rating
        updateProductRating(product);

        return convertToDTO(savedReview);
    }

    private void updateProductRating(Product product) {
        List<Review> reviews = reviewRepository.findByProductIdOrderByCreatedAtDesc(product.getId());
        if (!reviews.isEmpty()) {
            double avgRating = reviews.stream()
                    .mapToInt(Review::getRating)
                    .average()
                    .orElse(0.0);
            product.setRating(Math.round(avgRating * 10.0) / 10.0);
            productRepository.save(product);
        }
    }

    private ReviewDTO convertToDTO(Review review) {
        return ReviewDTO.builder()
                .id(review.getId())
                .username(review.getUser().getFullName())
                .rating(review.getRating())
                .comment(review.getComment())
                .staffReply(review.getStaffReply())
                .replyDate(review.getReplyDate())
                .createdAt(review.getCreatedAt())
                .build();
    }
}
