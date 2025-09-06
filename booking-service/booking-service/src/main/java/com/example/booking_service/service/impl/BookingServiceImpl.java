package com.example.booking_service.service.impl;

import com.example.booking_service.domain.BookingStatus;
import com.example.booking_service.dto.BookingRequest;
import com.example.booking_service.dto.SalonDTO;
import com.example.booking_service.dto.ServiceDTO;
import com.example.booking_service.dto.UserDTO;
import com.example.booking_service.entity.Booking;
import com.example.booking_service.entity.SalonReport;
import com.example.booking_service.repository.BookingRepository;
import com.example.booking_service.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
   private BookingRepository bookingRepository;
    @Override
    public Booking createBooking(BookingRequest booking, UserDTO user, SalonDTO salon, Set<ServiceDTO> serviceDTOSet) throws Exception {
        int totalDuration = serviceDTOSet.stream()
                .mapToInt(ServiceDTO::getDuration)
                .sum();

        LocalDateTime bookingStartTime = booking.getStartTime();
        LocalDateTime bookingEndTime = bookingStartTime.plusMinutes(totalDuration);

        boolean isSlotAvailable = isTimeSlotAvailable(salon, bookingStartTime, bookingEndTime);
        if (!isSlotAvailable) {
            throw new Exception("Time slot not available!");
        }

        int totalPrice = serviceDTOSet.stream().mapToInt(ServiceDTO::getPrice).sum();
        Set<Long> idList = serviceDTOSet.stream().map(ServiceDTO::getId).collect(Collectors.toSet());

        Booking newBooking = new Booking();
        newBooking.setCustomerId(user.getId());
        newBooking.setSalonId(salon.getId());
        newBooking.setServiceIds(idList);
        newBooking.setStatus(BookingStatus.PENDING);
        newBooking.setStartTime(bookingStartTime);
        newBooking.setEndTime(bookingEndTime);
        newBooking.setTotalPrice(totalPrice);

        return bookingRepository.save(newBooking);
    }



    public Boolean isTimeSlotAvailable(SalonDTO salonDTO , LocalDateTime bookingStartTime, LocalDateTime bookingEndTime ) throws Exception {


        List<Booking> existingBookings = getBookingBySalon(salonDTO.getId());

        LocalTime open = salonDTO.getOpenTime() != null ? salonDTO.getOpenTime() : LocalTime.of(9, 0);
        LocalTime close = salonDTO.getCloseTime() != null ? salonDTO.getCloseTime() : LocalTime.of(21, 0);

        LocalDateTime salonOpenTime = open.atDate(bookingStartTime.toLocalDate());
        LocalDateTime salonCloseTime = close.atDate(bookingStartTime.toLocalDate());


        if (bookingStartTime.isBefore(salonOpenTime) ||  bookingEndTime.isAfter(salonCloseTime)){
            throw new Exception("Booking time must be within salon's working hours  ");

        }

        for(Booking existingBooking : existingBookings){
            LocalDateTime existingBookingStartTime = existingBooking.getStartTime();

            LocalDateTime existingBookingEndTime = existingBooking.getEndTime();

            if(bookingStartTime.isBefore(existingBookingEndTime) && bookingEndTime.isAfter(existingBookingStartTime)){

                throw new Exception(" slot not available , choose different time .");

            }

            if (bookingStartTime.isEqual(existingBookingStartTime) || bookingEndTime.isEqual(existingBookingEndTime)){
                throw new Exception("slot not available , choose different time .");
            }
        }
        return true;
    }


    @Override
    public List<Booking> getBookingByCustomer(Long customerId) {
        return bookingRepository.findByCustomerId(customerId);
    }

    @Override
    public List<Booking> getBookingBySalon(Long salonId) {
        return bookingRepository.findBySalonId(salonId);
    }

    @Override
    public Booking getBookingById(Long id) throws Exception {

        Booking booking = bookingRepository.findById(id).orElse(null);

        if (booking == null){
            throw new Exception("Booking not found ");
        }

        return booking;
    }

    @Override
    public Booking updateBooking(Long bookingId, BookingStatus status) throws Exception {

        Booking  booking = getBookingById(bookingId);

        booking.setStatus(status);


        return bookingRepository.save(booking);
    }

    @Override
    public List<Booking> getBookingBYDate(LocalDate date, Long salonId) {

        List<Booking> allBookings = getBookingBySalon(salonId);

        if (date == null){
            return allBookings;
        }

       return allBookings.stream().filter(booking -> isSameDate(booking.getStartTime(), date) || isSameDate(booking.getEndTime() , date)).collect(Collectors.toList());
        


    }

    private boolean isSameDate(LocalDateTime dateTime, LocalDate date) {

        return dateTime.toLocalDate().isEqual(date);

    }

    @Override
    public SalonReport getSalonReport(Long salonId) {

        List<Booking> bookings = getBookingBySalon(salonId);

        Double totalEarnings = bookings.stream().mapToDouble(Booking ::getTotalPrice).sum();

        Integer totalBooking = bookings.size();

        List<Booking> cancelledBookings = bookings.stream()
                .filter(booking -> booking.getStatus().equals(BookingStatus.CANCELLED))
                .collect(Collectors.toList());


        Double totalRefund = cancelledBookings .stream().mapToDouble(Booking::getTotalPrice).sum();


        SalonReport report = new SalonReport();

        report.setSalonId(salonId);
        report.setCancelledBookings(cancelledBookings .size());


        report.setTotalEarnings(totalEarnings);
        report.setTotalRefund(totalRefund);
        report.setTotalBookings(totalBooking);


        return report;
    }
}
