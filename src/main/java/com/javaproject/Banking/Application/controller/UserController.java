package com.javaproject.Banking.Application.controller;

import com.javaproject.Banking.Application.dto.BankResponse;
import com.javaproject.Banking.Application.dto.UserRequest;
import com.javaproject.Banking.Application.service.impl.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    UserService userService;


    @PostMapping
    public BankResponse createAccount(@RequestBody UserRequest userRequest) {
        return userService.createAccount(userRequest);

    }


}
