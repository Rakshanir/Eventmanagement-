package com.ksquare.frameflow.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ksquare.frameflow.dto.request.BookingRequest;
import com.ksquare.frameflow.dto.response.BookingResponse;
import com.ksquare.frameflow.service.BookingService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/bookings")
public class BookingController {
    @Autowired
    private final BookingService bookingService;

    @PostMapping
    public BookingResponse create(@RequestBody BookingRequest request){
        return bookingService.createBooking(request);
    }

    @GetMapping
    public List<BookingResponse> getAll(){
        return bookingService.getAllevent_bookings();
    }

    @PutMapping("/{id}")
    public BookingResponse update(@PathVariable Long id, @RequestBody BookingRequest request){
        return bookingService.updateBooking(id, request);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        bookingService.deleteBooking(id);
        return "Deleted successfully";
    }

}


