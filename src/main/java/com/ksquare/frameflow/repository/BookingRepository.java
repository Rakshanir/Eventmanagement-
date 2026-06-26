package com.ksquare.frameflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ksquare.frameflow.entity.EventBooking;

public interface BookingRepository extends JpaRepository<EventBooking, Long> {

    


}
