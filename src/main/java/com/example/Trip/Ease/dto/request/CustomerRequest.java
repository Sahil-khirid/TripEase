package com.example.Trip.Ease.dto.request;

import com.example.Trip.Ease.Enum.Gender;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor//default constructor
@AllArgsConstructor//Parametrized constructor
@Getter
@Setter
public class CustomerRequest {
    private  String name;
    private  int age;
    private String email;
    private Gender gender;
}
