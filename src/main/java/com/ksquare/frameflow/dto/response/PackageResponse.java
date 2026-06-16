package com.ksquare.frameflow.dto.response;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data
public class PackageResponse {
     private Long packageId;
    private String packageName;
    private Double price;
    private String description;
    private LocalDate createDate;
    private List<String> features;
}
