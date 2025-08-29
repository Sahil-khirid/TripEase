package com.example.Trip.Ease.transformer;

import com.example.Trip.Ease.dto.request.CustomerRequest;
import com.example.Trip.Ease.dto.response.CustomerResponse;
import com.example.Trip.Ease.model.Customer;

public class CustomerTransformer {

    //RequestDTO converted to entity
    public static Customer customerRequestToCustomer(CustomerRequest customerRequest){
       return Customer.builder()
               .name(customerRequest.getName())
               .age(customerRequest.getAge())
               .email(customerRequest.getEmail())
               .gender(customerRequest.getGender())
               .build();
    }

    //Converted saved Entity to response DTO
    public static CustomerResponse customerTOCustomerResponse(Customer customer){

        return CustomerResponse.builder()
                .name(customer.getName())
                .age(customer.getAge())
                .email(customer.getEmail())
                .build();
    }




}
