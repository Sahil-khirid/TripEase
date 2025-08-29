package com.example.Trip.Ease.controller;


import com.example.Trip.Ease.Enum.Gender;
import com.example.Trip.Ease.dto.response.CustomerResponse;
import com.example.Trip.Ease.model.Customer;
import com.example.Trip.Ease.dto.request.CustomerRequest;
import com.example.Trip.Ease.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Customer")




public class CustomerController {
    @Autowired
    CustomerService customerService;
    @PostMapping("/add")
    public CustomerResponse addCustomer(@RequestBody CustomerRequest customerRequest){
        return customerService.addCustomer(customerRequest);
    }

    @GetMapping("/get-customer")

    public CustomerResponse getCustomer( @RequestParam int customerId){
        return customerService.getCustomer(customerId);
    }

    //get data by gender

    @GetMapping("/get/bygender/{gender}")

    public List<CustomerResponse> getByAllGender(@PathVariable("gender")Gender gender){

        return customerService.getByAllGender(gender);

    }

    //get data by age and gender

    @GetMapping("/get/age-And-gender")
    public List<CustomerResponse> getByAgeAndGender(@RequestParam("age") int age,@RequestParam("gender")Gender gender){
        return customerService.getByAgeAndGender(age,gender);
    }

    //get data by gender and age who's age is greater than 20

    @GetMapping("/get/gender-and-age-greater-than")

    public List<CustomerResponse> getGenderAgeGreater(@RequestParam("gender") Gender gender, @RequestParam("age") int age){
        return customerService.getGenderAgeGreater(gender,age);
    }
   
    
}
