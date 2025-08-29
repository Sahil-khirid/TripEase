package com.example.Trip.Ease.dto.response;

import com.example.Trip.Ease.Enum.Available;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class CabResponse {
    private int cab_id;
    private String cab_no;
    private String cab_model;
    private double per_km_rate;
    private boolean available;
    private DriverResponse driver;
}
