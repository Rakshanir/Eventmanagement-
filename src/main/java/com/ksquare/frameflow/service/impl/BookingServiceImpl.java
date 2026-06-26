package com.ksquare.frameflow.service.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ksquare.frameflow.dto.request.BookingRequest;
import com.ksquare.frameflow.dto.response.BookingResponse;
import com.ksquare.frameflow.entity.Customer;
import com.ksquare.frameflow.entity.EventBooking;
import com.ksquare.frameflow.entity.PackageEntity;
import com.ksquare.frameflow.repository.BookingRepository;
import com.ksquare.frameflow.repository.CustomerRepository;
import com.ksquare.frameflow.repository.PackageRepository;
import com.ksquare.frameflow.service.BookingService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor   
public class BookingServiceImpl implements BookingService {
   
    private final BookingRepository bookingRepository;
    private final CustomerRepository customerRepository;
    private final PackageRepository packageRepository;

    // ✅ CREATE BOOKING
    @Override
    public BookingResponse createBooking(BookingRequest request) {

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        PackageEntity packageEntity = packageRepository.findById(request.getPackageId())
                .orElseThrow(() -> new RuntimeException("Package not found"));

        EventBooking booking = EventBooking.builder()
                .eventType(request.getEventType())
                .venue(request.getVenue())
                .status(request.getStatus())
                .eventDate(request.getEventDate()) // ✅ IMPORTANT
                .createDate(LocalDate.now())
                .customer(customer)
                .packageEntity(packageEntity)
                .build();

        booking = bookingRepository.save(booking);

        return mapToResponse(booking);
    }

    // ✅ GET ALL BOOKINGS
    @Override
    public List<BookingResponse> getAllevent_bookings() {

        return bookingRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ✅ UPDATE BOOKING
    @Override
    public BookingResponse updateBooking(Long id, BookingRequest request) {

        EventBooking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        PackageEntity packageEntity = packageRepository.findById(request.getPackageId())
                .orElseThrow(() -> new RuntimeException("Package not found"));

        booking.setEventType(request.getEventType());
        booking.setVenue(request.getVenue());
        booking.setStatus(request.getStatus());
        booking.setEventDate(request.getEventDate()); // ✅ IMPORTANT
        booking.setCustomer(customer);
        booking.setPackageEntity(packageEntity);

        booking = bookingRepository.save(booking);

        return mapToResponse(booking);
    }

    // ✅ DELETE BOOKING
    @Override
    public void deleteBooking(Long id) {

        EventBooking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        bookingRepository.delete(booking);
    }

    // ✅ MAP ENTITY → RESPONSE DTO
    private BookingResponse mapToResponse(EventBooking booking) {

        return BookingResponse.builder()
                .customerId(booking.getCustomer().getCustomerId())
                .packageId(booking.getPackageEntity().getPackageId())
                .eventType(booking.getEventType())
                .eventDate(booking.getEventDate()) // ✅ IMPORTANT
                .venue(booking.getVenue())
                .status(booking.getStatus())
                .createDate(booking.getCreateDate().toString())
                .build();
    }
}
   
    
