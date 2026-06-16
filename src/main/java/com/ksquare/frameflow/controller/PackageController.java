package com.ksquare.frameflow.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;


import com.ksquare.frameflow.dto.request.PackageRequest;
import com.ksquare.frameflow.dto.response.PackageResponse;
import com.ksquare.frameflow.service.PackageService;

@RestController
@RequestMapping("/api/packages")

public class PackageController {
     @Autowired
    private PackageService packageService;

    
    @PostMapping
    public PackageResponse create(@RequestBody PackageRequest request) {
        return packageService.createPackage(request);
    }

    
    @GetMapping
    public List<PackageResponse> getAll() {
        return packageService.getAllPackages();
    }
@PutMapping("/{id}")
    public PackageResponse update(@PathVariable Long id,@RequestBody PackageRequest request) {
        return packageService.updatePackage(id, request);
    }

    
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        packageService.deletePackage(id);
        return "Package deleted successfully";
    }
   
    
}
