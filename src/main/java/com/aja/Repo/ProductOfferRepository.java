package com.aja.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aja.entity.ProductOffer;
@Repository
public interface ProductOfferRepository extends JpaRepository<ProductOffer,Long> {
	List<ProductOffer> findByProduct_Id(Long productId);

}
