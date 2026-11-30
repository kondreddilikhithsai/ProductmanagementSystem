package com.aja.Service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aja.Repo.ProductOfferRepository;
import com.aja.Repo.ProductRepository;
import com.aja.Service.ProductOfferService;
import com.aja.entity.ProductEntity;
import com.aja.entity.ProductOffer;
import com.aja.exception.ResourceNotFoundException;
@Service
public class ProductOfferServiceImpl implements ProductOfferService {
@Autowired
	private ProductOfferRepository offerRepository;
private ProductRepository productRepository;
	
	@Override
	public ProductOffer saveOffer(Long productId, ProductOffer productOffer) {
		ProductEntity product =productRepository.findById(productId).orElseThrow(()->new ResourceNotFoundException("Product not found with id:"+productId));
		productOffer.setProduct(product);
		
		return offerRepository.save(productOffer);
	}

	@Override
	public List<ProductOffer> fetchAllOffers() {
		
		return offerRepository.findAll();
	}

	@Override
	public List<ProductOffer> fetchOffersByProductId(Long productId) {
		
		return offerRepository.findByProduct_Id(productId);
	}

	@Override
	public ProductOffer fetchOfferRecord(Long id) {
		
	 return offerRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Offer not found withh id :"+id));
	}

	@Override
	public ProductOffer updateOffer(Long id, ProductOffer offer) {
		// Update Offer
	
			ProductOffer existingOffer = fetchOfferRecord(id);
	 
			existingOffer.setOfferTitle(offer.getOfferTitle());
			existingOffer.setOfferType(offer.getOfferType());
			existingOffer.setDescription(offer.getDescription());
			existingOffer.setDiscountPercentage(offer.getDiscountPercentage());
			existingOffer.setDiscountAmount(offer.getDiscountAmount());
			existingOffer.setMinimumPurchaseAmount(offer.getMinimumPurchaseAmount());
			existingOffer.setStartDate(offer.getStartDate());
			existingOffer.setEndDate(offer.getEndDate());
			existingOffer.setActive(offer.isActive());
			existingOffer.setTermsAndConditions(offer.getTermsAndConditions());
	 
			return offerRepository.save(existingOffer);
		
	}

	@Override
	public void deleteOffer(Long id) {
		ProductOffer fetchOfferRecord =fetchOfferRecord(id);
		offerRepository.delete(fetchOfferRecord);
		
	}

}
