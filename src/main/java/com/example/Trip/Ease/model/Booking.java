package com.example.Trip.Ease.model;

import com.example.Trip.Ease.Enum.Tripstatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Builder
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int booking_id;
    private String pickup;
    private String destination;
    private double tripdistance;
    @Enumerated(value = EnumType.STRING)
    private Tripstatus tripstatus;
    private double billamt;

    @CreationTimestamp
    Date bookedAt;

    @UpdateTimestamp
    Date lastupdate;


}
