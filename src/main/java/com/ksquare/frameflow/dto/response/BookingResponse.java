package com.ksquare.frameflow.dto.response;

import java.time.LocalDate;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BookingResponse {
    private Long customerId;
    private Long packageId;
    private String eventType;
    private LocalDate eventDate;
    private String venue;
    private String status;
    private String createDate;


}
