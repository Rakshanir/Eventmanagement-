package com.ksquare.frameflow.dto.request;

import java.time.LocalDate;

import lombok.Data;

@Data
public class BookingRequest {
    private Long customerId;
    private Long packageId;
    private String eventType;
    private LocalDate eventDate;
    private String venue;
    private String status;

}
