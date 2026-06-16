package com.ksquare.frameflow.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class CustomerRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @Pattern(regexp = "^[0-9]{10}$",
            message = "Mobile number must be 10 digits")
    private String mobile;

    @Email(message = "Invalid email format")
    private String email;

    private String address;

    
}