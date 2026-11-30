package com.aja.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aja.entity.Sellers;
@Repository
public interface ProductSellerRepository extends JpaRepository<Sellers, Long> {
Optional<Sellers>findBySellerCode(String sellerCode);
Optional<Sellers>findByEmail(String Email);
}
