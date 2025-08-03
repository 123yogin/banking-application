package com.javaproject.Banking.Application.utils;

import java.time.Year;

public class AccountUtils {

    public static final String ACCOUNT_EXITS_CODE = "001";
    public static final String ACCOUNT_EXISTS_MESSAGE = "This account already exists.";
    public static final String ACCOUNT_CREATION_CODE = "002";
    public static final String ACCOUNT_CREATION_MESSAGE = "Account is Successfully created.";
    public static final String ACCOUNT_NOT_EXISTS_MESSAGE = "This account does not exist.";

    public static String generateAccountNumber() {

        /*
         *2025 + randomsSixDigits
         */

        Year currentYear = Year.now();
        int min = 100000;
        int max = 999999;

        // GENERATE THE RANDOM NUMBER

        int randNumber = (int)Math.floor(Math.random() * (max - min + 1) + min);

        // CONVERT THE CURRENT YEAR AND RANDNUMBER TO THE STRING AND CONCATENATE THEM

        String year = String.valueOf(currentYear.getValue());
        String randomNumber = String.valueOf(randNumber);
        StringBuilder accountNumber = new StringBuilder();

        return accountNumber.append(year).append(randNumber).toString();


    }
}
