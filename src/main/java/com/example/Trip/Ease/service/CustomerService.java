package com.example.Trip.Ease.service;

import com.example.Trip.Ease.Enum.Gender;
import com.example.Trip.Ease.dto.response.CustomerResponse;
import com.example.Trip.Ease.exception.ResourceNotFoundException;
import com.example.Trip.Ease.model.Customer;
import com.example.Trip.Ease.repository.CustomerRepository;
import com.example.Trip.Ease.dto.request.CustomerRequest;
import com.example.Trip.Ease.transformer.CustomerTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class CustomerService {
    @Autowired
    CustomerRepository customerRepository;
    public CustomerResponse addCustomer(CustomerRequest customerRequest) {

        //RequestDTO converted to entity
        Customer customer= CustomerTransformer.customerRequestToCustomer(customerRequest);

        //saved entity to DB
        Customer savedCustomer=customerRepository.save(customer);

        //Converted saved Entity to response DTO
       return CustomerTransformer.customerTOCustomerResponse(savedCustomer);
    }

    public CustomerResponse getCustomer(int customerId) {
        Optional<Customer> customerOptional=customerRepository.findById(customerId);
        if(customerOptional.isEmpty()){
            throw new ResourceNotFoundException("Customer Not found with id "+customerId);
        }

        //Converted saved Entity to response DTO
        Customer savedCustomer=customerOptional.get();

        return CustomerTransformer.customerTOCustomerResponse(savedCustomer);

    }

    public List <CustomerResponse> getByAllGender(Gender gender) {

        List<Customer> customers=customerRepository.findByGender(gender);

        List<CustomerResponse> customerResponses=new ArrayList<>();

        for(Customer customer:customers){
            customerResponses.add(CustomerTransformer.customerTOCustomerResponse(customer));
        }
        return customerResponses;
    }

    public List<CustomerResponse> getByAgeAndGender(int age, Gender gender) {
        List<Customer>customers=customerRepository.findByAgeAndGender(age,gender);

        List<CustomerResponse>customerResponses=new ArrayList<>();
        for(Customer customer:customers){
            customerResponses.add(CustomerTransformer.customerTOCustomerResponse(customer));
        }
        return customerResponses;
    }

    public List<CustomerResponse> getGenderAgeGreater(Gender gender, int age) {
        List<Customer>customers=customerRepository.getGenderAgeGreater(gender,age);

        List<CustomerResponse>customerResponses=new ArrayList<>();

        for(Customer customer:customers){
            customerResponses.add(CustomerTransformer.customerTOCustomerResponse(customer));
        }
        return customerResponses;
    }
}
