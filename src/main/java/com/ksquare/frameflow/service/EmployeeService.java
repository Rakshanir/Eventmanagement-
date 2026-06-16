package com.ksquare.frameflow.service;

import java.util.List;
import com.ksquare.frameflow.dto.request.EmployeeRequest;
import com.ksquare.frameflow.dto.response.EmployeeResponse;

public interface EmployeeService {

    EmployeeResponse createEmployee(EmployeeRequest request);
    List<EmployeeResponse> getAllEmployees();
    EmployeeResponse updateEmployee(Long id, EmployeeRequest request);
    void deleteEmployee(Long id);
}