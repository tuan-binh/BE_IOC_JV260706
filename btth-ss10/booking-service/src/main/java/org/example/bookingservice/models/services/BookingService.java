package org.example.bookingservice.models.services;

import org.example.bookingservice.models.dto.requests.BookingReq;
import org.example.bookingservice.models.entities.Booking;

public interface BookingService {

    Booking createBooking(BookingReq req);

}
