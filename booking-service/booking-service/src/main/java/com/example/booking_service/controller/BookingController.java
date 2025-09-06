package com.example.booking_service.controller;

import com.example.booking_service.domain.BookingStatus;
import com.example.booking_service.dto.*;
import com.example.booking_service.entity.Booking;
import com.example.booking_service.entity.SalonReport;
import com.example.booking_service.mapper.BookingMapper;
import com.example.booking_service.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Provider;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestBody BookingRequest bookingRequest , @RequestParam Long salonId) throws Exception {

        UserDTO user = new UserDTO();
        user.setId(1L);

        SalonDTO salon = new SalonDTO();
        salon.setId(salonId);
        salon.setOpenTime(LocalTime.of(9, 0));   // salon opening time
        salon.setCloseTime(LocalTime.of(21, 0)); // salon closing time

        Set<ServiceDTO> serviceDTOSet = new HashSet<>();

        ServiceDTO serviceDTO = new ServiceDTO();
        serviceDTO.setId(1L);
        serviceDTO.setPrice(399);
        serviceDTO.setDuration(45);
        serviceDTO.setName("haircut for me ");

        serviceDTOSet.add(serviceDTO);


        Booking booking =  bookingService.createBooking(bookingRequest, user, salon,serviceDTOSet);



        return ResponseEntity.ok(booking);
    }




    @GetMapping("/salon")
    public ResponseEntity<Set<BookingDTO>> getBookingBySalon(  ){


        List<Booking> bookings =bookingService.getBookingBySalon(1L);

        return ResponseEntity.ok(getBooingDTOs(bookings));
    }



    private Set<BookingDTO> getBooingDTOs(List<Booking>  bookings){

        return bookings.stream().map(booking -> {
            return BookingMapper.toDTO(booking);

        }).collect(Collectors.toSet());
    }



    @GetMapping("/{bookingId}")
    public ResponseEntity<BookingDTO> getBookingById(@PathVariable Long bookingId  ) throws Exception {


        Booking booking =bookingService.getBookingById(bookingId);

        return ResponseEntity.ok(BookingMapper.toDTO(booking));
    }


    @PutMapping("/{bookingId}/status")
    public ResponseEntity<BookingDTO> updateBookingStatus(@PathVariable Long bookingId , @RequestParam BookingStatus status) throws Exception {


        Booking booking =bookingService.updateBooking(bookingId ,status);

        return ResponseEntity.ok(BookingMapper.toDTO(booking));
    }


    @GetMapping("/slots/salon/{salonId}/")
    public ResponseEntity<List<BookingSlotDTO>> getBookedSlot(@PathVariable Long salonId , @RequestParam LocalDate  date) throws Exception {



       List<Booking>  bookings =bookingService.getBookingBYDate(date,salonId);

       List<BookingSlotDTO> slotDTOS = bookings.stream().map(booking -> {
           BookingSlotDTO slotDTO = new BookingSlotDTO();
           slotDTO.setStartTime(booking.getStartTime());
           slotDTO.setEndTime(booking.getEndTime());
           return slotDTO;
       }).collect(Collectors.toList());


       return ResponseEntity.ok(slotDTOS);
    }

    @GetMapping("/report")
    public ResponseEntity<SalonReport> getSalonReport() throws Exception {



        SalonReport report = bookingService.getSalonReport(1L);


        return ResponseEntity.ok(report);
    }



}

