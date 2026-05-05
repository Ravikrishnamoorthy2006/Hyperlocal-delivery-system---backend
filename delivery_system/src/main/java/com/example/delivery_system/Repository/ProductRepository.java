package com.example.delivery_system.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.delivery_system.Entity.ProductEntity;
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    
}
