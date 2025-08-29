package com.example.Trip.Ease.service;

import com.example.Trip.Ease.dto.request.BookingRequest;
import com.example.Trip.Ease.dto.response.BookingResponse;
import com.example.Trip.Ease.exception.ResourceNotFoundException;
import com.example.Trip.Ease.model.Booking;
import com.example.Trip.Ease.model.Cab;
import com.example.Trip.Ease.model.Customer;
import com.example.Trip.Ease.model.Driver;
import com.example.Trip.Ease.repository.BookingRepository;
import com.example.Trip.Ease.repository.CabRepository;
import com.example.Trip.Ease.repository.CustomerRepository;
import com.example.Trip.Ease.repository.DriverRepository;
import com.example.Trip.Ease.transformer.BookingTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    CabRepository cabRepository;
    @Autowired
    CustomerRepository customerRepository;
    @Autowired
    DriverRepository driverRepository;

    @Autowired
    BookingRepository bookingRepository;

    @Autowired
    JavaMailSender javaMailSender;


    public BookingResponse addbooking(BookingRequest bookingRequest, int customerId) {
        // 1. Check if the customer exists in DB
        Optional<Customer> customerInfo=customerRepository.findById(customerId);
        if(customerInfo.isEmpty()){
            throw new ResourceNotFoundException("Customer not exist for ID" +customerInfo);
        }

        //customer exist extract customer data
        Customer customer=customerInfo.get();

        //check cab is avaialable and assign the cab
       Cab availablecab=cabRepository.getAvailableCabRandomly();
       //if cab is not avaialable
       if(availablecab==null){
           throw new ResourceNotFoundException("Cab are not available");
       }

        // 3. Transform BookingRequest into Booking entity
        // Pass cab's per_km_rate so bill = distance × rate
       Booking booking=BookingTransformer.bookingRequestToBooking(bookingRequest,availablecab.getPer_km_rate());

       // Save booking in DB
       Booking savedBooking=bookingRepository.save(booking);
       //made that cab unavailable which is assign to the booking
       availablecab.setAvailable(false);
       //added booking details to customer
       customer.getBooking().add(savedBooking);


        // 6. Find driver of this cab
       Driver driver=driverRepository.getDriverByCabId(availablecab.getCab_id());

       //assign bookind details to the driver
       driver.getBookings().add(savedBooking);

        // Save updated customer and driver back to DB
       Customer savedCustomer=customerRepository.save(customer);
       Driver savedDriver=driverRepository.save(driver);

        sendEmail(savedCustomer);
        // 8. Convert saved booking into response object with cab, driver, and customer details
       return BookingTransformer.bookingToBookingResponse(savedBooking,savedCustomer,availablecab,savedDriver);


    }

    public void sendEmail(Customer customer){

        String text="Congragulations " +customer.getName()+ "has been succesfully booked";
        SimpleMailMessage simpleMailMessage=new SimpleMailMessage();
        simpleMailMessage.setFrom("sahilkhirid.sits.comp@gmail.com");
        simpleMailMessage.setTo(customer.getEmail());
        simpleMailMessage.setSubject("Cab Booked");
        simpleMailMessage.setText(text);

        javaMailSender.send(simpleMailMessage);
    }
}
