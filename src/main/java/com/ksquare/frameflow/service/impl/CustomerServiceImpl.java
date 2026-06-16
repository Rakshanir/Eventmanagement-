package com.ksquare.frameflow.service.impl;
import com.ksquare.frameflow.service.CustomerService;
import com.ksquare.frameflow.dto.request.CustomerRequest;
import com.ksquare.frameflow.dto.response.CustomerResponse;
import com.ksquare.frameflow.entity.Customer;
import com.ksquare.frameflow.exception.ResourceNotFoundException;
import com.ksquare.frameflow.repository.CustomerRepository;
import com.ksquare.frameflow.validator.CustomValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomValidator validator;

    @Override
    public CustomerResponse createCustomer(CustomerRequest request) {

        validator.validateCustomer(request);

        Customer customer = Customer.builder()
                .name(request.getName())
                .mobile(request.getMobile())
                .email(request.getEmail())
                .address(request.getAddress())
                .createdDate(LocalDateTime.now())
                .build();

        customerRepository.save(customer);

        return mapToResponse(customer);
    }

    @Override
    public List<CustomerResponse> getAllCustomers() {

        return customerRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public CustomerResponse updateCustomer(Long id,
                                           CustomerRequest request) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found with id : " + id));

        customer.setName(request.getName());
        customer.setMobile(request.getMobile());
        customer.setEmail(request.getEmail());
        customer.setAddress(request.getAddress());
        customer.setUpdatedDate(LocalDateTime.now());
                            
        customerRepository.save(customer);

        return mapToResponse(customer);
    }

    @Override
    public void deleteCustomer(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found with id : " + id));

        customerRepository.delete(customer);
    }

    private CustomerResponse mapToResponse(Customer customer) {

        return CustomerResponse.builder()
                .customerId(customer.getCustomerId())
                .name(customer.getName())
                .mobile(customer.getMobile())
                .email(customer.getEmail())
                .address(customer.getAddress())
                .createdDate(customer.getCreatedDate().toString())
                //.updatedDate(customer.getUpdatedDate().toString())
                .build();
    }
}