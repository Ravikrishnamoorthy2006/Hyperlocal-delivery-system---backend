package com.example.delivery_system.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.delivery_system.Entity.D_vendorEntity;

public interface D_vendorRepository extends JpaRepository<D_vendorEntity, String>  {
    
}
