package com.example.Trip.Ease.model;

import com.example.Trip.Ease.Enum.Gender;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Builder
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cust_id;
    private  String name;
    @Column(nullable = false)
    private  int age;
    @Column(unique = true)
    private String email;

    @Enumerated(value = EnumType.STRING)
    private Gender gender;

    @OneToMany
    @JoinColumn
    List<Booking> booking=new ArrayList<>();
}
