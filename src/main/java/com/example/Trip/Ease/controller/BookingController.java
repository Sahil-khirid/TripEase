package com.example.Trip.Ease.controller;

import com.example.Trip.Ease.dto.request.BookingRequest;
import com.example.Trip.Ease.dto.response.BookingResponse;
import com.example.Trip.Ease.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/booking")
public class BookingController {
    @Autowired
    BookingService bookingService;
    @PostMapping("/customer/{customer_id}")
    public BookingResponse addbooking(@RequestBody BookingRequest bookingRequest,
                                      @PathVariable("customer_id") int customer_id){
        return bookingService.addbooking(bookingRequest,customer_id);
    }
}
