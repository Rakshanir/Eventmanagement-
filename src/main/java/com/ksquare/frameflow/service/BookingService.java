package com.ksquare.frameflow.service;

import java.util.List;

import com.ksquare.frameflow.dto.request.BookingRequest;
import com.ksquare.frameflow.dto.request.PackageRequest;
import com.ksquare.frameflow.dto.response.BookingResponse;

public interface BookingService {
    BookingResponse createBooking(BookingRequest request);
    List<BookingResponse> getAllevent_bookings();
    BookingResponse updateBooking(Long id, BookingRequest request);
    void deleteBooking(Long id);

}
