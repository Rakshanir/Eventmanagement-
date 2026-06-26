package com.ksquare.frameflow.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import com.ksquare.frameflow.dto.request.EmployeeRequest;
import com.ksquare.frameflow.dto.response.EmployeeResponse;
import com.ksquare.frameflow.entity.Employee;
import com.ksquare.frameflow.repository.EmployeeRepository;
import com.ksquare.frameflow.service.EmployeeService;

@Service
public class EmployeeServiceImp implements EmployeeService {
@Autowired
    private EmployeeRepository employeeRepository;
    public EmployeeResponse createEmployee(EmployeeRequest request) {
        Employee emp = new Employee();
        emp.setName(request.getName());
        emp.setRole(request.getRole());
        emp.setMobile(request.getMobile());
        emp.setAvailabilityStatus(request.getAvailabilityStatus());
        Employee saved = employeeRepository.save(emp);

        EmployeeResponse res = new EmployeeResponse();
        res.setEmployeeId(saved.getEmployeeId());
        res.setName(saved.getName());
        res.setRole(saved.getRole());
        res.setMobile(saved.getMobile());
        res.setAvailabilityStatus(saved.getAvailabilityStatus());
       return res;
    }

    
    public List<EmployeeResponse> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(emp -> {
                    EmployeeResponse res = new EmployeeResponse();
                    res.setEmployeeId(emp.getEmployeeId());
                    res.setName(emp.getName());
                    res.setRole(emp.getRole());
                    res.setMobile(emp.getMobile());
                    res.setAvailabilityStatus(emp.getAvailabilityStatus());
                    return res;
                })
                .collect(Collectors.toList());
    }

   
    public EmployeeResponse updateEmployee(Long id, EmployeeRequest request) {

        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        emp.setName(request.getName());
        emp.setRole(request.getRole());
        emp.setMobile(request.getMobile());
        emp.setAvailabilityStatus(request.getAvailabilityStatus());

        Employee updated = employeeRepository.save(emp);

        EmployeeResponse res = new EmployeeResponse();
        res.setEmployeeId(updated.getEmployeeId());
        res.setName(updated.getName());
        res.setRole(updated.getRole());
        res.setMobile(updated.getMobile());
        res.setAvailabilityStatus(updated.getAvailabilityStatus());
        return res;
    }
        public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
}