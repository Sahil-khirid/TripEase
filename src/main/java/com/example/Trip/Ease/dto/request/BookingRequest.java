package com.example.Trip.Ease.dto.request;

import com.example.Trip.Ease.Enum.Tripstatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class BookingRequest {
    private String pickup;
    private String destination;
    private double tripdistance;
}
