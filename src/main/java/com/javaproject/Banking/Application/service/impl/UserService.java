package com.javaproject.Banking.Application.service.impl;

import com.javaproject.Banking.Application.dto.BankResponse;
import com.javaproject.Banking.Application.dto.UserRequest;


public interface UserService {

    BankResponse createAccount(UserRequest userRequest);

}
