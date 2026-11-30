package com.aja.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
@Entity
@Table(name="Product_images")
public class ProductImage {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="Product_id",nullable =false)
	private ProductEntity product;
	
	private String imageUrl;
	private String imageType;
	private Integer displayOrder;
	private boolean isPrimary;
	private LocalDateTime createdDate;
@PrePersist
	public void onCreate()
	{
		createdDate=LocalDateTime.now();
	}
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public ProductEntity getProduct() {
	return product;
}
public void setProduct(ProductEntity product) {
	this.product = product;
}
public String getImageUrl() {
	return imageUrl;
}
public void setImageUrl(String imageUrl) {
	this.imageUrl = imageUrl;
}
public String getImageType() {
	return imageType;
}
public void setImageType(String imageType) {
	this.imageType = imageType;
}
public Integer getDisplayOrder() {
	return displayOrder;
}
public void setDisplayOrder(Integer displayOrder) {
	this.displayOrder = displayOrder;
}
public boolean isPrimary() {
	return isPrimary;
}
public void setPrimary(boolean isPrimary) {
	this.isPrimary = isPrimary;
}
public LocalDateTime getCreatedDate() {
	return createdDate;
}
public void setCreatedDate(LocalDateTime createdDate) {
	this.createdDate = createdDate;
}
	

}
