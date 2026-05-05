package com.example.delivery_system.Service;

import org.springframework.stereotype.Service;

import com.example.delivery_system.Entity.RiderEntity;
import com.example.delivery_system.Repository.RiderRepository;
@Service
public class RiderService {
    private  RiderRepository riderRepository;
    // here when rider entity ri_status is yes then the d_vendor gives product to rider and rider delivers the product to r_vendor if no the process wont'occur;
    //give code accordingly u should find by status if no then rider not available if yes delivery should proceed;
    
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
