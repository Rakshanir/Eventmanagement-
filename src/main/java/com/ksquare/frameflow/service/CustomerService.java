package com.ksquare.frameflow.service;



import com.ksquare.frameflow.dto.request.CustomerRequest;
import com.ksquare.frameflow.dto.response.CustomerResponse;

import java.util.List;

public interface CustomerService {

    CustomerResponse createCustomer(CustomerRequest request);

    List<CustomerResponse> getAllCustomers();

    CustomerResponse updateCustomer(Long id, CustomerRequest request);

    void deleteCustomer(Long id);
}