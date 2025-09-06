package com.example.booking_service.service;

import com.example.booking_service.domain.BookingStatus;
import com.example.booking_service.dto.BookingRequest;
import com.example.booking_service.dto.SalonDTO;
import com.example.booking_service.dto.ServiceDTO;
import com.example.booking_service.dto.UserDTO;
import com.example.booking_service.entity.Booking;
import com.example.booking_service.entity.SalonReport;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface BookingService {

    Booking createBooking (BookingRequest booking , UserDTO ser , SalonDTO salon , Set <ServiceDTO> serviceDTOSet) throws Exception;

    List<Booking> getBookingByCustomer( Long customerId);

    List<Booking> getBookingBySalon(Long salonId);

    Booking getBookingById (Long id ) throws Exception;
    Booking updateBooking(Long bookingId , BookingStatus status ) throws Exception;

    List<Booking> getBookingBYDate (LocalDate date , Long salonId);


    SalonReport getSalonReport(Long salonId);


}
