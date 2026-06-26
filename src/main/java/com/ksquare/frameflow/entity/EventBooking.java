package com.ksquare.frameflow.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Table(name = "event_bookings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventBooking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_id")   
    private Long bookingId;        

    @Column(name = "event_type")
    private String eventType;

    private String venue;
    private String status;

    @Column(name = "event_date")
    private LocalDate eventDate;   

    @Column(name = "created_date")
    private LocalDate createDate;

    @ManyToOne
    @JoinColumn(name = "customer_id")   
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "package_id")    
    private PackageEntity packageEntity;
}

