package com.ksquare.frameflow.dto.response;



import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerResponse {

    private Long customerId;
    private String name;
    private String mobile;
    private String email;
    private String address;
    private String createdDate;
    //private String updatedDate;
}