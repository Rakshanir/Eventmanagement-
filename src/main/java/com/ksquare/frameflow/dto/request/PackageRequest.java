package com.ksquare.frameflow.dto.request;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data
public class PackageRequest {
      
    private String packageName;
    private Double price;
    private String description;
    private LocalDate createDate;
    private List<String> features;
    
}
