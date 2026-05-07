package com.example.delivery_system.Service;

import org.springframework.stereotype.Service;

import com.example.delivery_system.Entity.RiderEntity;
import com.example.delivery_system.Repository.RiderRepository;
@Service
public class RiderService {
    private  RiderRepository riderRepository;
    
    public String addRider(RiderEntity rider) {
        riderRepository.save(rider);
        return "Rider added successfully";
    }
    public String getallRiders() {
        return riderRepository.findAll().toString();
    }
    public String deliverProductToR_vendor(Long riderId, String rVendorId) {
        RiderEntity rider = riderRepository.findById(riderId).orElse(null);
        if (rider == null) {
            return "Rider not found";
        }
        if (!"yes".equalsIgnoreCase(rider.getRi_status())) {
            return "Rider is not available for delivery";
        }
        
        return "Product delivered successfully to R_vendor with ID: " + rVendorId;
    }
}
