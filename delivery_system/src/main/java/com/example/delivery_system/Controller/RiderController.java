package com.example.delivery_system.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.delivery_system.Entity.RiderEntity;
import com.example.delivery_system.Service.RiderService;

@RestController
public class RiderController {
    private RiderService riderService;
    ///fill the code
    /// add methods for CRUD operations on RiderEntity for post and get;
    /// write controller logic for getallRiders and addRider methods
    @PostMapping("/riders")
    public String addRider(RiderEntity rider) {
        return riderService.addRider(rider);
    }
    @GetMapping("/riders")
    public String getallRiders() {
        return riderService.getallRiders();
    }
}
