package com.example.Trip.Ease.transformer;

import com.example.Trip.Ease.dto.request.CabRequest;
import com.example.Trip.Ease.dto.response.CabResponse;
import com.example.Trip.Ease.model.Cab;
import com.example.Trip.Ease.model.Driver;

public class CabTransformer {

    public static Cab cabRequestToCab(CabRequest cabRequest){

        //Dto to enity
        return Cab.builder()
                .cab_no(cabRequest.getCab_no())
                .cab_model(cabRequest.getCab_model())
                .per_km_rate(cabRequest.getPer_Km_rate())
                .available(true)
                .build();
    }

    public static CabResponse cabToCabResponse(Cab cab, Driver driver){
        return CabResponse.builder()
                .cab_id(cab.getCab_id())
                .cab_no(cab.getCab_no())
                .cab_model(cab.getCab_model())
                .per_km_rate(cab.getPer_km_rate())
                .available(cab.isAvailable())
                .driver(DriverTransformer.driverToDriverResponse(driver))
                .build();
    }

}
