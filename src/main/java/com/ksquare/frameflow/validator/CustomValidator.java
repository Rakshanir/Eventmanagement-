package com.ksquare.frameflow.validator;

import com.ksquare.frameflow.dto.request.CustomerRequest;
import org.springframework.stereotype.Component;

@Component
public class CustomValidator {

    public void validateCustomer(CustomerRequest request) {

        if (request.getName() == null || request.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name is required");
        }

        if (request.getMobile() == null ||
                !request.getMobile().matches("^[0-9]{10}$")) {
            throw new IllegalArgumentException("Invalid mobile number");
        }
    }
}