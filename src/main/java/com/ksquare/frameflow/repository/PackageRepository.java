package com.ksquare.frameflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ksquare.frameflow.entity.PackageEntity;

public interface PackageRepository  extends JpaRepository<PackageEntity, Long> {

    
} 
