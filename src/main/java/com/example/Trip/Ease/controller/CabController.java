package com.example.Trip.Ease.controller;

import com.example.Trip.Ease.dto.request.CabRequest;
import com.example.Trip.Ease.dto.response.CabResponse;
import com.example.Trip.Ease.service.CabService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cab")
public class CabController {
    @Autowired
    CabService cabService;

    @PostMapping("/add-cab/{driver_id}")
    public CabResponse addCab(@RequestBody CabRequest cabRequest,@PathVariable("driver_id") int driver_id){
        return cabService.addCab(cabRequest,driver_id);

    }

//    public CabResponse getcab(@RequestParam int cab_id){
//        return cabService.getData(cab_id);
//    }


}
