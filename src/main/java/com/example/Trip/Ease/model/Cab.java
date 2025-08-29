package com.example.Trip.Ease.model;

import com.example.Trip.Ease.Enum.Available;
import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Builder
public class Cab {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cab_id;
    @Column(unique = true,nullable = false)
    private String cab_no;
    private String cab_model;
    private double per_km_rate;
    private boolean available=true;
}
