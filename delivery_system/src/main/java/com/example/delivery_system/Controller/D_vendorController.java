package com.example.delivery_system.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.delivery_system.Entity.D_vendorEntity;
import com.example.delivery_system.Service.D_vendorService;

@RestController

public class D_vendorController {
    private D_vendorService d_vendorService;
    ///fill the code
    /// add methods for CRUD operations on D_vendorEntity for post and get;
    @GetMapping("/d_vendors")
    public String getallD_vendors() {
        return d_vendorService.getallD_vendors();
    }
    @PostMapping("/d_vendors")
    public String addD_vendor(@RequestBody D_vendorEntity d_vendor) {
        return d_vendorService.addD_vendor(d_vendor);
    }
}
