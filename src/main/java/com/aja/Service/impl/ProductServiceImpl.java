package com.aja.Service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aja.Dto.ProductRequest;
import com.aja.Dto.ProductResponse;
import com.aja.Repo.ProductRepository;
import com.aja.Service.ProductService;
import com.aja.entity.ProductEntity;
import com.aja.exception.ResourceNotFoundException;
@Service
public class ProductServiceImpl implements ProductService {
@Autowired
	private ProductRepository productRepository;
	@Override
	public ProductResponse saveProduct(ProductRequest request) {
		ProductEntity product =  new ProductEntity();
		copyRequestToProduct(request,product);
		product.setActive(true);
		ProductEntity saveProduct= productRepository.save(product);
		return convertToResponse(saveProduct);
	}

	private ProductResponse convertToResponse(ProductEntity saveProduct) {
		ProductResponse response = new ProductResponse();
		 
		response.setId(saveProduct.getId());
		response.setProductName(saveProduct.getProductName());
		response.setBrand(saveProduct.getBrand());
		response.setCategory(saveProduct.getCategory());
		response.setSubCategory(saveProduct.getSubCategory());
		response.setModelNumber(saveProduct.getModelNumber());
		response.setDescription(saveProduct.getDescription());
		response.setManufacturer(saveProduct.getManufacturer());
		response.setCountryOfOrigin(saveProduct.getCountryOfOrigin());
		response.setPrice(saveProduct.getPrice());
		response.setMrp(saveProduct.getMrp());
		response.setDiscountPercentage(saveProduct.getDiscountPercentage());
		response.setGstPercentage(saveProduct.getGstPercentage());
		response.setQuantity(saveProduct.getQuantity());
		response.setStockStatus(saveProduct.getStockStatus());
		response.setSku(saveProduct.getSku());
		response.setWarranty(saveProduct.getWarranty());
		response.setReturnPolicy(saveProduct.getReturnPolicy());
		response.setActive(saveProduct.isActive());
		response.setCreatedBy(saveProduct.getCreatedBy());
		response.setUpdateBy(saveProduct.getUpdateBy());
		response.setCreatedDate(saveProduct.getCreatedDate());
		response.setUpdatedDate(saveProduct.getUpdatedDate());
		return response;
	}

	private void copyRequestToProduct(ProductRequest request, ProductEntity product) {
		product.setProductName(request.getProductName());
		product.setBrand(request.getBrand());
		product.setCategory(request.getCategory());
		product.setSubCategory(request.getSubCategory());
		product.setModelNumber(request.getModelNumber());
		product.setDescription(request.getDescription());
		product.setManufacturer(request.getManufacturer());
		product.setCountryOfOrigin(request.getCountryOfOrigin());
		product.setPrice(request.getPrice());
		product.setMrp(request.getMrp());
		product.setDiscountPercentage(request.getDiscountPercentage());
		product.setGstPercentage(request.getGstPercentage());
		product.setQuantity(request.getQuantity());
		product.setStockStatus(request.getStockStatus());
		product.setSku(request.getSku());
		product.setWarranty(request.getWarranty());
		product.setReturnPolicy(request.getReturnPolicy());
 
		
	}

	@Override
	public List<ProductResponse> fetchAllProducts() {
		List<ProductEntity> products = productRepository.findAll();
		List<ProductResponse> resProduct = new ArrayList<>();
		for(ProductEntity product : products)
		{
			resProduct.add(convertToResponse(product));
		}
		return resProduct;
	}

	@Override
	public ProductResponse fetchProductRecord(Long id) {
		
		ProductEntity product= findProductById(id);
		return convertToResponse(product);
	}

	private ProductEntity findProductById(Long id) {
		
		return productRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Product not found with id "+id));
	}

	@Override
	public ProductResponse updateProduct(Long id, ProductRequest request) {
		
		ProductEntity product =  findProductById(id);
		copyRequestToProduct(request,product);
		
		ProductEntity updateProduct= productRepository.save(product);
		return convertToResponse(updateProduct);
	}

	@Override
	public void softDelete(Long id) {
		ProductEntity product =  findProductById(id);
		product.setActive(false);
		productRepository.save(product);

	}

	@Override
	public List<ProductResponse> searchByName(String productName) {
List<ProductEntity> products = productRepository.findByProductNameContainingIgnoreCase(productName);
		
		List<ProductResponse> resProduct=new ArrayList<>();
		for(ProductEntity product:products)
		{
			resProduct.add(convertToResponse(product));
		}
		return resProduct;
	}

	@Override
	public List<ProductResponse> searchByBrand(String brand) {
List<ProductEntity> products = productRepository.findByBrandIgnoreCase(brand);
		
		List<ProductResponse> resProduct=new ArrayList<>();
		for(ProductEntity product:products)
		{
			resProduct.add(convertToResponse(product));
		}
		return resProduct;
	}

	@Override
	public List<ProductResponse> searchByCategory(String category) {
List<ProductEntity> products = productRepository.findByCategoryIgnoreCase(category);
		
		List<ProductResponse> resProduct=new ArrayList<>();
		for(ProductEntity product:products)
		{
			resProduct.add(convertToResponse(product));
		}
		return resProduct;
	}
	
}