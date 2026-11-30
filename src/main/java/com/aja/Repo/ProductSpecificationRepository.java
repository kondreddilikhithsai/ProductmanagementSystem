package com.aja.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aja.entity.ProductSpecification;
@Repository
public interface ProductSpecificationRepository extends JpaRepository<ProductSpecification, Long> {

	List<ProductSpecification> findByProduct_id(Long productId);
}
