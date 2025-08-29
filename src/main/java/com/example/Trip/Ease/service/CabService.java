package com.example.Trip.Ease.service;

import com.example.Trip.Ease.dto.request.CabRequest;
import com.example.Trip.Ease.dto.response.CabResponse;
import com.example.Trip.Ease.exception.ResourceNotFoundException;
import com.example.Trip.Ease.model.Cab;
import com.example.Trip.Ease.model.Driver;
import com.example.Trip.Ease.repository.CabRepository;
import com.example.Trip.Ease.repository.DriverRepository;
import com.example.Trip.Ease.transformer.CabTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class CabService {
    @Autowired
    CabRepository cabRepository;
    @Autowired
    DriverRepository driverRepository;
    public CabResponse addCab( CabRequest cabRequest,int driver_id) {
        Optional<Driver> driverInfo=driverRepository.findById(driver_id);
        if(driverInfo.isEmpty()){
            throw new ResourceNotFoundException("Driver ID not found for "+driver_id);
        }
        Driver driver=driverInfo.get();
        Cab cab= CabTransformer.cabRequestToCab(cabRequest);
        driver.setCab(cab);

        Driver saveDriver=driverRepository.save(driver);//save both driver and cab

        return CabTransformer.cabToCabResponse(saveDriver.getCab(),saveDriver);
    }

//    public CabResponse getData(int cab_id,int driver_id){
//
//
//        Optional<Cab> cabData=cabRepository.findById(cab_id);
//        if(cabData.isEmpty()){
//            throw new ResourceNotFoundException("Cab id not found for id "+cabData);
//        }
//
//        Cab savedData=cabData.get();
//
//        return CabTransformer.cabToCabResponse(savedData);
//    }
}
