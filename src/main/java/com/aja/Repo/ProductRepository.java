package com.aja.Repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aja.entity.ProductEntity;
@Repository
public interface ProductRepository extends JpaRepository<ProductEntity,Long> {
	
	Optional<ProductEntity> findByProductCode(String productCode);
	
	List<ProductEntity>findByProductNameContainingIgnoreCase(String productName);
	
	List<ProductEntity> findByCategoryIgnoreCase(String catgeory);
	
	List<ProductEntity> findByBrandIgnoreCase(String brand);

}
