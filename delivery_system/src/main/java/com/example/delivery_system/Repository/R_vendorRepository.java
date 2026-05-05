package com.example.delivery_system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.delivery_system.Entity.R_vendorEntity;

public interface R_vendorRepository extends JpaRepository<R_vendorEntity, String> {
    
}
