package com.ksquare.frameflow.dto.response;

import lombok.Data;

@Data
public class EmployeeResponse {

    private Long employeeId;
    private String name;
    private String role;
    private String mobile;
    private String availabilityStatus;
}