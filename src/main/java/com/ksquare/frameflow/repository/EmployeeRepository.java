package com.ksquare.frameflow.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.ksquare.frameflow.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByName(String name);
    Optional<Employee> findByRole(String role);
    Optional<Employee> findByMobile(String mobile);
    Optional<Employee> findByAvailabilityStatus(String availabilityStatus);
}