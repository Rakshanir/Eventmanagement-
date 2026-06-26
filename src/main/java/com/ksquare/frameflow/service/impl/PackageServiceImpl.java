package com.ksquare.frameflow.service.impl;

import com.ksquare.frameflow.dto.request.PackageRequest;
import com.ksquare.frameflow.dto.response.PackageResponse;
import com.ksquare.frameflow.entity.FeatureEntity;
import com.ksquare.frameflow.entity.PackageEntity;
import com.ksquare.frameflow.repository.PackageRepository;
import com.ksquare.frameflow.service.PackageService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PackageServiceImpl implements PackageService {
     @Autowired
    private PackageRepository packageRepository;

    @Override
    public PackageResponse createPackage(PackageRequest request) {

        PackageEntity entity = new PackageEntity();

        entity.setPackageName(request.getPackageName());
        entity.setDescription(request.getDescription());
        entity.setPrice(request.getPrice());
        entity.setCreateDate(request.getCreateDate());

        List<FeatureEntity> features = request.getFeatures()
                .stream()
                .map(name -> {
                    FeatureEntity f = new FeatureEntity();
                    f.setFeatureName(name);
                    return f;
                })
                .collect(Collectors.toList());

        entity.setFeatures(features);

        PackageEntity saved = packageRepository.save(entity);

        return mapToResponse(saved);
    }

    @Override
    public List<PackageResponse> getAllPackages() {
        return packageRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PackageResponse updatePackage(Long id, PackageRequest request) {

        PackageEntity entity = packageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Package not found"));

        entity.setPackageName(request.getPackageName());
        entity.setDescription(request.getDescription());
        entity.setPrice(request.getPrice());
        entity.setCreateDate(request.getCreateDate());

        List<FeatureEntity> features = request.getFeatures()
                .stream()
                .map(name -> {
                    FeatureEntity f = new FeatureEntity();
                    f.setFeatureName(name);
                    return f;
                })
                .collect(Collectors.toList());

        entity.setFeatures(features);

        PackageEntity updated = packageRepository.save(entity);

        return mapToResponse(updated);
    }

    @Override
    public void deletePackage(Long id) {
        packageRepository.deleteById(id);
    }

    private PackageResponse mapToResponse(PackageEntity entity) {

        PackageResponse response = new PackageResponse();

        response.setPackageId(entity.getPackageId());
        response.setPackageName(entity.getPackageName());
        response.setDescription(entity.getDescription());
        response.setPrice(entity.getPrice());
        response.setCreateDate(entity.getCreateDate());

        List<String> features = entity.getFeatures()
                .stream()
                .map(FeatureEntity::getFeatureName)
                .collect(Collectors.toList());

        response.setFeatures(features);

        return response;
    }
}