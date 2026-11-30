package com.aja.Service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.aja.Repo.ProductImageRepository;
import com.aja.Repo.ProductRepository;
import com.aja.Service.ProductImageService;
import com.aja.entity.ProductEntity;
import com.aja.entity.ProductImage;
import com.aja.exception.ResourceNotFoundException;

@Service
public class ProductImageServiceImpl implements ProductImageService {

	private final Path uploadDirectory = Paths.get("uploads","product-images").toAbsolutePath().normalize();
	@Autowired
	private ProductImageRepository imageRepository;
	@Autowired
	private ProductRepository productRepository;
	@Override
	public ProductImage uploadProductImage(Long productId, MultipartFile file) {
		if(file==null||file.isEmpty()) {
			throw new IllegalArgumentException("Please select an image file.");
		}
		String contentType=file.getContentType();
		if(contentType==null||!(contentType.equalsIgnoreCase("image/jpeg")
				|| contentType.equalsIgnoreCase("image/png") || contentType.equalsIgnoreCase("image/webp"))) {
			throw new IllegalArgumentException("Only JPEG, PNG, WEBP images are allowed");
		}
		if(file.getSize()>5*1024*1024) {
			throw new IllegalArgumentException("Image size must not exceed 5 mb");
		}
		ProductEntity product=productRepository.findById(productId)
				.orElseThrow(()->new ResourceNotFoundException("Product not found with id:" +productId));
		String extension;
		if("image/png".equalsIgnoreCase(contentType)) {
			extension=".png";
		}else if("image/webp".equalsIgnoreCase(contentType)) {
			extension=".webp";
		}else{
			extension=".jpg";
		}
		String filename=UUID.randomUUID()+extension;
		Path targetPath=uploadDirectory.resolve(filename).normalize();
		try {
			Files.createDirectories(uploadDirectory);
			file.transferTo(targetPath);
		}catch(IOException e){
			throw new RuntimeException("Failed to save updloaded image.",e);
		}
		List<ProductImage> existingImages=imageRepository.findByProduct_Id(productId);
		ProductImage image=new ProductImage();
		image.setProduct(product);
		image.setImageUrl("/product-images/"+filename);
		image.setImageType(contentType);
		image.setDisplayOrder(existingImages.size()+1);
		image.setPrimary(existingImages.isEmpty());

		return imageRepository.save(image);
	}
 
	@Override
	public ProductImage saveProductImage(Long productId, ProductImage image) {
		 
		ProductEntity product = productRepository.findById(productId).orElseThrow(()->new ResourceNotFoundException("Product not found "+productId));
		image.setProduct(product);
		return imageRepository.save(image);
		
	}
 
	@Override
	public List<ProductImage> fetachAllImage() {
		// TODO Auto-generated method stub
		return imageRepository.findAll();
	}
 
	@Override
	public List<ProductImage> fetchImagesByProductId(Long productId) {
		if (!productRepository.existsById(productId)) {
			throw new ResourceNotFoundException("Product not found with ID: " + productId);
		}
		return imageRepository.findByProduct_Id(productId);
	}

	@Override
	public ProductImage fetchImageRecord(Long id) {
		// TODO Auto-generated method stub
		return imageRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("image not found with id:"+id));
	}
 
	@Override
	public ProductImage updateProductImage(Long id, ProductImage image) {
		ProductImage existingImage = fetchImageRecord(id);
		existingImage.setImageUrl(image.getImageUrl());
		existingImage.setImageType(image.getImageType());
		existingImage.setDisplayOrder(image.getDisplayOrder());
		existingImage.setPrimary(image.isPrimary());
		return imageRepository.save(existingImage);
	}
 
	@Override
	public void deleteProductImage(Long id) {
		ProductImage existingImage = fetchImageRecord(id);
		imageRepository.delete(existingImage);
 
	}
}
