package com.javaproject.Banking.Application.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequest {

    private String firstName;
    private String lastName;
    private String email;
    private String otherName;
    private String gender;
    private String phone;
    private String address;
    private String stateOfOrigin;
    private String alternatePhoneNumber;
    private String status;

}
