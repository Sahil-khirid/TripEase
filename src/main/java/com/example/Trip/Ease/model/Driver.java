package com.example.Trip.Ease.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor//default constructor
@AllArgsConstructor//Parametrized constructor
@Getter
@Setter
@Entity
@Builder
public class Driver {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int driver_id;
    private String name;
    @Column(nullable = false)
    private int age;
    @Column(unique = true)
    private String email_id;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name="driver_id")//to change the foreign key name in db
    List<Booking> bookings=new ArrayList<>();

    //one to one relationship
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "cab_id")
    private Cab cab;
}
