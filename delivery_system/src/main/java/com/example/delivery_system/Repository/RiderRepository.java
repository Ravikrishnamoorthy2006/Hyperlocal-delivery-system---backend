package com.example.delivery_system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.delivery_system.Entity.RiderEntity;

public interface RiderRepository extends JpaRepository<RiderEntity, Long> {
    
}
