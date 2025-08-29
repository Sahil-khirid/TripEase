package com.example.Trip.Ease.controller;

import com.example.Trip.Ease.dto.request.DriverRequest;
import com.example.Trip.Ease.dto.response.DriverResponse;
import com.example.Trip.Ease.model.Driver;
import com.example.Trip.Ease.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/driver")
public class DriverController {
    @Autowired
    DriverService driverService;
    @PostMapping("/set/driver-data")

    public DriverResponse setDriverData(@RequestBody DriverRequest driverRequest){
        return driverService.setDriverData(driverRequest);
    }

    @GetMapping("/get/driver-data")

    public DriverResponse getDriverData(@RequestParam int driver_id){
        return driverService.getDriverData(driver_id);
    }

}
