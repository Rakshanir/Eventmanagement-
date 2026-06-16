package com.ksquare.frameflow.service;
import java.util.List;
import com.ksquare.frameflow.dto.request.PackageRequest;
import com.ksquare.frameflow.dto.response.PackageResponse;
import com.ksquare.frameflow.service.PackageService;
public interface PackageService {
    
 PackageResponse createPackage(PackageRequest request);

    List<PackageResponse> getAllPackages();

    PackageResponse updatePackage(Long id, PackageRequest request);

    void deletePackage(Long id);
}
