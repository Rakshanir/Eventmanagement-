package com.ksquare.frameflow.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ksquare.frameflow.dto.request.PackageRequest;
import com.ksquare.frameflow.dto.response.PackageResponce;
import com.ksquare.frameflow.service.PackageService;

@RestController
@RequestMapping("/api/packages")
public class PackageController {
    @Autowired
    private PackageService service;
    @PostMapping
    public PackageResponce createPackage(@RequestBody PackageRequest request) {
        return service.createPackage(request);
    }
    @GetMapping
    public List<PackageResponce> getAllPackages() {
        return service.getAllPackages();
    }
}
