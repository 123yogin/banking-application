package com.javaproject.Banking.Application.service.impl;

import com.javaproject.Banking.Application.dto.EmailDetails;

public interface EmailService {

    void sendEmailAlert(EmailDetails emailDetails);
    // void sendEmailWithAttachment(EmailDetails emailDetails);

}
