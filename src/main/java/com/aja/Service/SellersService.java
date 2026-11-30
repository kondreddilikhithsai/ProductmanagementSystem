package com.aja.Service;

import java.util.List;

import com.aja.entity.Sellers;

public interface SellersService {

	Sellers saveSeller(Sellers seller);
	List<Sellers> fetchAllSellers();
	Sellers fetchSellerRecord(Long id);
	Sellers updateSellers(Long id,Sellers seller);
	void deleteSellers(Long id);
	Sellers fetchSellerByCode(String sellerCode);
	Sellers fetchSellerByEmail(String email);
	
}
