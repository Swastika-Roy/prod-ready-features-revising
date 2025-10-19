package com.product_ready_features.prodReadyFeatures.repository;

import com.product_ready_features.prodReadyFeatures.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity,Long> {
}
