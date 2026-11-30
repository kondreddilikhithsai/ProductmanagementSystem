package com.aja.Service;

import java.util.List;

import com.aja.entity.ProductReview;

public interface ProductReviewService {
	ProductReview saveReview(Long productId,ProductReview review);
	
	List<ProductReview> fetchAllReviews();
	List<ProductReview> fetchReviewsByProductId(Long productId);
	List<ProductReview> fetchReviewsByRating(Long ProductId, Integer rating);
	ProductReview fetchReviewRecord(Long id);
	ProductReview updateReview(Long id,ProductReview review);
	void deleteReview(Long id);

}
