package com.ksquare.frameflow.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ksquare.frameflow.dto.request.PackageRequest;
import com.ksquare.frameflow.dto.response.PackageResponce;
import com.ksquare.frameflow.entity.FeatureEntity;
import com.ksquare.frameflow.entity.PackageEntity;
import com.ksquare.frameflow.repository.PackageRepository;

@Service
public class PackageService {
    @Autowired
    private PackageRepository repository;

    
    public PackageResponce createPackage(PackageRequest request) {

        
        PackageEntity pkg = new PackageEntity();
        pkg.setPackageName(request.getPackageName());
        pkg.setPrice(request.getPrice());

        List<FeatureEntity> featureList = request.getFeatures()
                .stream()
                .map(name -> {
                    FeatureEntity f = new FeatureEntity();
                    f.setFeatureName(name);
                    return f;
                })
                .collect(Collectors.toList());

        pkg.setFeatures(featureList);

        
        PackageEntity saved = repository.save(pkg);

        
        PackageResponce response = new PackageResponce();
        response.setPackageId(saved.getPackageId());
        response.setPackageName(saved.getPackageName());
        response.setPrice(saved.getPrice());

        List<String> featureNames = saved.getFeatures()
                .stream()
                .map(FeatureEntity::getFeatureName)
                .collect(Collectors.toList());

        response.setFeatures(featureNames);

        return response;
    }

    
    public List<PackageResponce> getAllPackages() {
        return repository.findAll()
                .stream()
                .map(pkg -> {
                    PackageResponce res = new PackageResponce();
                    res.setPackageId(pkg.getPackageId());
                    res.setPackageName(pkg.getPackageName());
                    res.setPrice(pkg.getPrice());

                    List<String> features = pkg.getFeatures()
                            .stream()
                            .map(FeatureEntity::getFeatureName)
                            .collect(Collectors.toList());

                    res.setFeatures(features);

                    return res;
                })
                .collect(Collectors.toList());
    }
}