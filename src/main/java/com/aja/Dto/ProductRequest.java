package com.aja.Dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public class ProductRequest {
	@NotBlank(message="Product name is required")
	@Size(max=150, message="Product name not be exceeded.As,Character lengthhn is maximun 150 ")
	private String productName;
	@NotBlank(message="brand name is required ")
	private String brand;
	@NotBlank(message="category name is required")
	private String category;
	
	private String subCategory;
	private String modelNumber;
	private String description;
	private String manufacturer;
	private String countryOfOrigin;
	
	@NotNull(message="price cannot be null-validation error")
	@DecimalMin(value="0.0", inclusive=false,message="price must be zero")
	private BigDecimal price;
	@NotNull(message="mrp cannot be null")
	@DecimalMin(value="0.0", inclusive=false,message="mrp must be zero")
	private BigDecimal mrp;
	@NotNull(message="discount cannot be null")
	@PositiveOrZero(message="Discount cannot be negative-validation")
	private BigDecimal discountPercentage;
	@NotNull(message="GST cannot be null")
	@PositiveOrZero(message="GST cannot be negative-validation")
	private BigDecimal gstPercentage;
	@NotNull(message="Quantity cannot be null")
	@PositiveOrZero(message="Quantity cannot be negative-validation")
	private Integer quantity;
	private String stockStatus;
	private String sku; //stock keeping unit
	private String warranty;
	private String returnPolicy;
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getSubCategory() {
		return subCategory;
	}
	public void setSubCategory(String subCategory) {
		this.subCategory = subCategory;
	}
	public String getModelNumber() {
		return modelNumber;
	}
	public void setModelNumber(String modelNumber) {
		this.modelNumber = modelNumber;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getManufacturer() {
		return manufacturer;
	}
	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}
	public String getCountryOfOrigin() {
		return countryOfOrigin;
	}
	public void setCountryOfOrigin(String countryOfOrigin) {
		this.countryOfOrigin = countryOfOrigin;
	}
	public BigDecimal getPrice() {
		return price;
	}
	public void setPrice(BigDecimal price) {
		this.price = price;
	}
	public BigDecimal getMrp() {
		return mrp;
	}
	public void setMrp(BigDecimal mrp) {
		this.mrp = mrp;
	}
	public BigDecimal getDiscountPercentage() {
		return discountPercentage;
	}
	public void setDiscountPercentage(BigDecimal discountPercentage) {
		this.discountPercentage = discountPercentage;
	}
	public BigDecimal getGstPercentage() {
		return gstPercentage;
	}
	public void setGstPercentage(BigDecimal gstPercentage) {
		this.gstPercentage = gstPercentage;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public String getStockStatus() {
		return stockStatus;
	}
	public void setStockStatus(String stockStatus) {
		this.stockStatus = stockStatus;
	}
	public String getSku() {
		return sku;
	}
	public void setSku(String sku) {
		this.sku = sku;
	}
	public String getWarranty() {
		return warranty;
	}
	public void setWarranty(String warranty) {
		this.warranty = warranty;
	}
	public String getReturnPolicy() {
		return returnPolicy;
	}
	public void setReturnPolicy(String returnPolicy) {
		this.returnPolicy = returnPolicy;
	}
	
	

}
