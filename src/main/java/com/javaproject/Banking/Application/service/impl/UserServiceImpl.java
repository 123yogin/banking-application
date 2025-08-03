package com.javaproject.Banking.Application.service.impl;

import com.javaproject.Banking.Application.dto.AccountInfo;
import com.javaproject.Banking.Application.dto.BankResponse;
import com.javaproject.Banking.Application.dto.EmailDetails;
import com.javaproject.Banking.Application.dto.UserRequest;
import com.javaproject.Banking.Application.entity.User;
import com.javaproject.Banking.Application.repository.UserRepository;
import com.javaproject.Banking.Application.utils.AccountUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    EmailService emailService;

    @Override
    public BankResponse createAccount(UserRequest userRequest) {
        /*
            * creation of account - saving the data into database
            * check is user already have an account
         */
        if(userRepository.existsByEmail(userRequest.getEmail())){

            return BankResponse.builder()
                    .responseCode(AccountUtils.ACCOUNT_EXITS_CODE)
                    .responseMessage(AccountUtils.ACCOUNT_EXISTS_MESSAGE)
                    .accountInfo(null)
                    .build();

        }
        User newUser = User.builder()
                .firstName(userRequest.getFirstName())
                .lastName(userRequest.getLastName())
                .otherName(userRequest.getOtherName())
                .gender(userRequest.getGender())
                .address(userRequest.getAddress())
                .stateOfOrigin(userRequest.getStateOfOrigin())
                .accountBalance(BigDecimal.ZERO)
                .email(userRequest.getEmail())
                .phone(userRequest.getPhone())
                .accountNumber(AccountUtils.generateAccountNumber())
                .alternatePhoneNumber(null)
                .status("ACTIVE")
                .build();

        User savedUser = userRepository.save(newUser);

        //send email alerts
        EmailDetails emailDetails = EmailDetails.builder()
                .recipient(userRequest.getEmail())
                .messageBody("Congratulation! Your Account Has been Successfully Created. \nYour Account Details: \n " +
                        "Account Name: "+savedUser.getFirstName()+" "+savedUser.getLastName()+"\n" +
                        "Account Number: "+savedUser.getAccountNumber())
                .build();
        emailService.sendEmailAlert(emailDetails);


        return BankResponse.builder()
                .responseCode(AccountUtils.ACCOUNT_CREATION_CODE)
                .responseMessage(AccountUtils.ACCOUNT_CREATION_MESSAGE)
                .accountInfo(AccountInfo.builder()
                        .accountBalance(savedUser.getAccountNumber())
                        .accountNumber(AccountUtils.generateAccountNumber())
                        .accountName(savedUser.getFirstName() + " " + savedUser.getLastName() + " " + savedUser.getOtherName())
                        .build())
                .build();

    }
}
