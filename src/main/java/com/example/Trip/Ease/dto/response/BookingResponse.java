package com.example.Trip.Ease.dto.response;

import com.example.Trip.Ease.Enum.Tripstatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponse {

    private String pickup;
    private String destination;
    private double tripdistance;

    private Tripstatus tripstatus;
    private double billamt;
    private Date bookedAt;
    private  Date lastupdate;

    private CustomerResponse customer;
    private CabResponse cab;
}
