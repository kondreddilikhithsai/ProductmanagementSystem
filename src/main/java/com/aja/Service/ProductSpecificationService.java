package com.aja.Service;

import com.aja.entity.ProductSpecification;

public interface ProductSpecificationService {
	ProductSpecification saveSpecification(Long productId,ProductSpecification specification );
	ProductSpecification fetchSpecificationByProductId(Long productId );
	ProductSpecification updateSpecificaition(Long productId,ProductSpecification specification);
   void deleteSpecification(Long id);
}
