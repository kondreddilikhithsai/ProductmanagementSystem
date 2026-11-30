package com.aja.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aja.entity.ProductReview;
@Repository
public interface ProductReviewRepository extends JpaRepository<ProductReview, Long> {
	List<ProductReview> findByProduct_Id(Long productId);
	List<ProductReview> findByProduct_IdAndRating(Long productyId,Integer rating);
	

}
