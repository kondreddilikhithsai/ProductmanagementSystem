package com.aja.Service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aja.Repo.ProductRepository;
import com.aja.Repo.ProductSpecificationRepository;
import com.aja.Service.ProductSpecificationService;
import com.aja.entity.ProductEntity;
import com.aja.entity.ProductSpecification;
import com.aja.exception.ResourceNotFoundException;
@Service
public class ProductSpecificationServiceImpl implements ProductSpecificationService {
@Autowired
	private ProductSpecificationRepository specificationRepository;
@Autowired
private ProductRepository productRepository;
	@Override
	public ProductSpecification saveSpecification(Long productId, ProductSpecification specification) {
		
		ProductEntity p =productRepository.findById(productId).orElseThrow(()->new ResourceNotFoundException("Specification nor found with Id:"+productId));
		specification.setProduct(p);
		return specificationRepository.save(specification);
				
	}

	@Override
	public ProductSpecification fetchSpecificationByProductId(Long productId) {
		return specificationRepository.findById(productId).orElseThrow(()->new ResourceNotFoundException("Specification not found with Id:"+productId));
	}

	@Override
	public ProductSpecification updateSpecificaition(Long productId, ProductSpecification specification) {
		ProductSpecification existingSpecification = fetchSpecificationByProductId(productId);
		existingSpecification.setScreenSize(specification.getScreenSize());
		existingSpecification.setDisplayType(specification.getDisplayType());
		existingSpecification.setResolution(specification.getResolution());
		existingSpecification.setOperatingSystem(specification.getOperatingSystem());
		existingSpecification.setRefereshRate(specification.getRefereshRate());
		existingSpecification.setRam(specification.getRam());
		existingSpecification.setStorage(specification.getStorage());
		existingSpecification.setProcessor(specification.getProcessor());
		existingSpecification.setBatteryCapacity(specification.getBatteryCapacity());
		existingSpecification.setHdmiPort(specification.getHdmiPort());
		existingSpecification.setUsbPort(specification.getUsbPort());
		existingSpecification.setConnectivity(specification.getConnectivity());
		existingSpecification.setWeight(specification.getWeight());
		return specificationRepository.save(existingSpecification);
	}

	@Override
	public void deleteSpecification(Long id) {
		ProductSpecification specification=specificationRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("specification not found with id:"+id));
		specificationRepository.delete(specification);
	}

}
