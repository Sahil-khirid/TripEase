package com.example.Trip.Ease.service;

import com.example.Trip.Ease.dto.request.DriverRequest;
import com.example.Trip.Ease.dto.response.DriverResponse;
import com.example.Trip.Ease.exception.ResourceNotFoundException;
import com.example.Trip.Ease.model.Driver;
import com.example.Trip.Ease.repository.DriverRepository;
import com.example.Trip.Ease.transformer.DriverTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DriverService {
    @Autowired

    DriverRepository driverRepository;
    public DriverResponse setDriverData(DriverRequest driverRequest) {

        //DTO converted to entity
        Driver driver= DriverTransformer.driverRequestToDriver(driverRequest);

        Driver savedDriver=driverRepository.save(driver);

        return DriverTransformer.driverToDriverResponse(savedDriver);


    }

    public DriverResponse getDriverData(int driver_id){
        Optional<Driver> driverOptional=driverRepository.findById(driver_id);

        if(driverOptional.isEmpty()){
            throw new ResourceNotFoundException("Driver not found with ID: " + driver_id);
        }

        Driver savedDriver= driverOptional.get();

        return DriverTransformer.driverToDriverResponse(savedDriver);
    }
}
