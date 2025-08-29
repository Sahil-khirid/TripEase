package com.example.Trip.Ease.transformer;

import com.example.Trip.Ease.Enum.Tripstatus;
import com.example.Trip.Ease.dto.request.BookingRequest;
import com.example.Trip.Ease.dto.response.BookingResponse;
import com.example.Trip.Ease.model.Booking;
import com.example.Trip.Ease.model.Cab;
import com.example.Trip.Ease.model.Customer;
import com.example.Trip.Ease.model.Driver;

public class BookingTransformer {

    public static Booking bookingRequestToBooking(BookingRequest bookingRequest,double
                                                  per_km_rate){
        return Booking.builder()
                .pickup(bookingRequest.getPickup())
                .destination(bookingRequest.getDestination())
                .tripdistance(bookingRequest.getTripdistance())
                .tripstatus(Tripstatus.prg)
                .billamt(bookingRequest.getTripdistance()*per_km_rate)
                .build();

    }

    public static BookingResponse bookingToBookingResponse(Booking booking ,Customer customer, Cab cab, Driver driver){
        return BookingResponse.builder()
                .pickup(booking.getPickup())
                .destination(booking.getDestination())
                .tripdistance(booking.getTripdistance())
                .tripstatus(booking.getTripstatus())
                .billamt(booking.getBillamt())
                .bookedAt(booking.getBookedAt())
                .lastupdate(booking.getLastupdate())
                .customer(CustomerTransformer.customerTOCustomerResponse(customer))
                .cab(CabTransformer.cabToCabResponse(cab,driver))
                .build();
    }
}
