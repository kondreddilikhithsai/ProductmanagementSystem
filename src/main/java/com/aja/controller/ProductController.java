package com.aja.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.aja.Dto.ProductRequest;
import com.aja.Dto.ProductResponse;
import com.aja.Service.ProductImageService;
import com.aja.Service.ProductService;
import com.aja.entity.ProductImage;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/products")
@CrossOrigin(origins="http://localhost:5173/")
public class ProductController {
	@Autowired
	private ProductService productService;
	
	@Autowired
	private ProductImageService imageService;
	
	@PostMapping
	public ResponseEntity<ProductResponse> saveProduct(@Valid @RequestBody ProductRequest request){
		ProductResponse response =productService.saveProduct(request);
		return new ResponseEntity<>(response,HttpStatus.CREATED);
	}
	@GetMapping
	public ResponseEntity<List<ProductResponse>> fetchAllProducts()
	{
		List<ProductResponse> products= productService.fetchAllProducts();
		return ResponseEntity.ok(products);
	}
     @GetMapping("/{id}")
	public ResponseEntity<ProductResponse> fetchProductRecord(@PathVariable Long id)
	{
		ProductResponse productResponse =productService.fetchProductRecord(id);
		return ResponseEntity.ok(productResponse);
		
	}
     
     @PutMapping("/{id}")
     public ResponseEntity<ProductResponse> updateProduct(@PathVariable Long id,@RequestBody ProductRequest request)
     {
    	 ProductResponse productResponse = productService.updateProduct(id, request);
    	 return ResponseEntity.ok(productResponse);
     }
     @DeleteMapping("/{id}")
     public ResponseEntity<Void> deleteProduct(@PathVariable Long id)
     {
    	  productService.softDelete(id);
    	  return ResponseEntity.noContent().build();
     }
     @GetMapping("/search")
     public ResponseEntity<List<ProductResponse>> searchByName(@RequestParam String productName )
     {
    	 return ResponseEntity.ok(productService.searchByName(productName));
     }
     
     @GetMapping("/brand/{brand}")
     public ResponseEntity<List<ProductResponse>> searchByBrand(@PathVariable String brand) {
    	 return ResponseEntity.ok(productService.searchByBrand(brand));
     }
     
     @GetMapping("/category/{category}")
     public ResponseEntity<List<ProductResponse>> searchByCategory(@PathVariable String brand) {
    	 return ResponseEntity.ok(productService.searchByCategory(brand));
     }
     
     @PostMapping(value="{productId}/images",consumes="multipart/form-data")
 	public ResponseEntity<Map<String,Object>> uploadProductImage(@PathVariable Long productId,@RequestParam("file") MultipartFile file){
 	ProductImage savedImage = imageService.uploadProductImage(productId, file);
 	 
 	Map<String, Object> response = new HashMap<>();
 	response.put("id", savedImage.getId());
 	response.put("imageUrl", savedImage.getImageUrl());
 	response.put("imageType", savedImage.getImageType());
 	response.put("displayOrder", savedImage.getDisplayOrder());
 	response.put("primary", savedImage.isPrimary());

 	return new ResponseEntity<>(response, HttpStatus.CREATED);

 }
     @GetMapping("{product}/images")
     public  ResponseEntity fetchProductImage(@PathVariable Long productId)
     {
    	 List<ProductImage> images=imageService.fetchImagesByProductId(productId);
    	 List<Map<String,Object>> response =new ArrayList<>();
    	 for(ProductImage image:images)
    	 {
    		Map<String,Object> imageData= new HashMap<>();
    		imageData.put("id", image.getId());
			imageData.put("imageUrl", image.getImageUrl());
			imageData.put("imageType", image.getImageType());
			imageData.put("displayOrder", image.getDisplayOrder());
			imageData.put("primary", image.isPrimary());
 response.add(imageData);
    	 }
    	 return ResponseEntity.ok(response);
     }

	
}
