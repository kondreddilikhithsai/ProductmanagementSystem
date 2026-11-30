package com.aja.Service;

import java.util.List;

import com.aja.entity.ProductOffer;

public interface ProductOfferService {

	ProductOffer saveOffer(Long productId,ProductOffer productOffer);
	List<ProductOffer> fetchAllOffers();
	List<ProductOffer> fetchOffersByProductId(Long productId);
	ProductOffer fetchOfferRecord(Long id);
	ProductOffer updateOffer(Long id,ProductOffer offer);
	void deleteOffer(Long id);
	
}
