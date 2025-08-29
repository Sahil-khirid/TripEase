package com.example.Trip.Ease.dto.response;

import lombok.*;

@NoArgsConstructor//default constructor
@AllArgsConstructor//Parametrized constructor
@Getter
@Setter
@Builder
public class CustomerResponse {
    private  String name;
    private  int age;
    private String email;
}
