package com.aja.Service;

import java.util.List;

import com.aja.Dto.ProductRequest;
import com.aja.Dto.ProductResponse;

public interface ProductService {
	 ProductResponse saveProduct(ProductRequest request);
	 List<ProductResponse>fetchAllProducts();
	ProductResponse fetchProductRecord(Long id);
	ProductResponse updateProduct(Long id,ProductRequest request);
	void softDelete(Long id);
    List<ProductResponse> searchByName(String productName);
    List<ProductResponse> searchByBrand(String brand);
    List<ProductResponse> searchByCategory(String category);
}
