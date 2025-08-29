package com.example.Trip.Ease.transformer;

import com.example.Trip.Ease.dto.request.DriverRequest;
import com.example.Trip.Ease.dto.response.DriverResponse;
import com.example.Trip.Ease.model.Driver;

public class DriverTransformer {

    //RequestDTO to entity

    public static Driver driverRequestToDriver(DriverRequest driverRequest){
        return Driver.builder()
                .name(driverRequest.getName())
                .age(driverRequest.getAge())
                .email_id(driverRequest.getEmail_id())
                .build();

    }

    //convert entity to DTO

    public static DriverResponse driverToDriverResponse(Driver driver){
        return DriverResponse.builder()
                .name(driver.getName())
                .age(driver.getAge())
                .build();
    }
}
