package com.aja.Service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aja.Repo.ProductRepository;
import com.aja.Repo.ProductReviewRepository;
import com.aja.Service.ProductReviewService;
import com.aja.entity.ProductEntity;
import com.aja.entity.ProductReview;
import com.aja.exception.ResourceNotFoundException;
@Service
public class ProductReviewServiceImpl implements ProductReviewService {
	@Autowired
	private ProductReviewRepository reviewRepository;
	private ProductRepository productRepository;

	@Override
	public ProductReview saveReview(Long productId, ProductReview review) {
		ProductEntity p = productRepository.findById(productId).orElseThrow(()->new ResourceNotFoundException("Review not found wit id:"+productId));
		review.setProduct(p);
	
				return reviewRepository.save(review);
	}

	@Override
	public List<ProductReview> fetchAllReviews() {
		return reviewRepository.findAll();
		
	}

	@Override
	public List<ProductReview> fetchReviewsByProductId(Long productId) {
		return reviewRepository.findByProduct_Id(productId);
	}

	@Override
	public List<ProductReview> fetchReviewsByRating(Long ProductId, Integer rating) {
		return reviewRepository.findByProduct_IdAndRating(ProductId,rating);
	}

	@Override
	public ProductReview fetchReviewRecord(Long id) {
		return reviewRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("review nor found wiit id:"+id));
	}

	@Override
	public ProductReview updateReview(Long id, ProductReview review) {
		ProductReview existingReview = fetchReviewRecord(id);
		 
		existingReview.setCustomerName(review.getCustomerName());
		existingReview.setRating(review.getRating());
		existingReview.setReviewTitle(review.getReviewTitle());
		existingReview.setReviewComment(review.getReviewComment());
		existingReview.setVerificationPurchase(review.isVerificationPurchase());
		existingReview.setActive(review.isActive());
 
		return reviewRepository.save(existingReview);
	}

	@Override
	public void deleteReview(Long id) {
		ProductReview existingReview = fetchReviewRecord(id);
		reviewRepository.delete(existingReview);

	}

}
