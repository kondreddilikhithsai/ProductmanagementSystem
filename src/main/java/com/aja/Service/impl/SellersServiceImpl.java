package com.aja.Service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aja.Repo.ProductSellerRepository;
import com.aja.Service.SellersService;
import com.aja.entity.Sellers;
import com.aja.exception.ResourceNotFoundException;
@Service
public class SellersServiceImpl implements SellersService {
@Autowired
	private ProductSellerRepository sellerRepository;
	@Override
	public Sellers saveSeller(Sellers seller) {
		return sellerRepository.save(seller);
	}

	@Override
	public List<Sellers> fetchAllSellers() {
		return sellerRepository.findAll();
	}

	@Override
	public Sellers fetchSellerRecord(Long id) {
		return sellerRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("seller not found with id:"+id));
	
	}

	@Override
	public Sellers updateSellers(Long id, Sellers seller) {
		Sellers existingSeller = fetchSellerRecord(id);
		 
		existingSeller.setSellerCode(seller.getSellerCode());
		existingSeller.setEmail(seller.getEmail());
		existingSeller.setMobileNumber(seller.getMobileNumber());
		existingSeller.setAddress(seller.getAddress());
		existingSeller.setCity(seller.getCity());
		existingSeller.setState(seller.getState());
		existingSeller.setPostalCode(seller.getPostalCode());
		existingSeller.setGstNumber(seller.getGstNumber());
		existingSeller.setActive(seller.isActive());
 
		return sellerRepository.save(existingSeller);
 
	}

	@Override
	public void deleteSellers(Long id) {
Sellers existingSeller = fetchSellerRecord(id);
		
		sellerRepository.delete(existingSeller);

	}

	@Override
	public Sellers fetchSellerByCode(String sellerCode) {
		return sellerRepository.findBySellerCode(sellerCode).orElseThrow(()->new ResourceNotFoundException("seller not found with code:"+sellerCode));
	}

	@Override
	public Sellers fetchSellerByEmail(String email) {
		return sellerRepository.findByEmail(email).orElseThrow(()->new ResourceNotFoundException("seller not found with email:"+email));
	}

}
