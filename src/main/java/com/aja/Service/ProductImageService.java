package com.aja.Service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.aja.entity.ProductImage;

public interface ProductImageService {
	ProductImage uploadProductImage(Long productId,MultipartFile file);
	ProductImage saveProductImage(Long productId,ProductImage image);
	List<ProductImage> fetachAllImage();
	List<ProductImage> fetchImagesByProductId(Long productId);
	ProductImage fetchImageRecord(Long id);
	ProductImage updateProductImage(Long id,ProductImage image);
	void deleteProductImage(Long id);
	

}
