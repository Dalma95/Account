package com.example.Account.service;

import com.example.Account.exception.EmailSendingException;
import com.example.Account.model.UserAccount;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(UserAccount user) throws EmailSendingException {

        String accountUrl = "http://localhost:8080/api/account/" + user.getId();

        final String applicationName = "AccountServiceApp";
        final String supportEmail = "accountservice@support.com";

        String body =String.format("Subject: Welcome to " + applicationName + "!\n\n" +
                "Hello " + user.getFirstName() + ",\n\n" +
                "We're excited to let you know that your account for " + applicationName + " has been successfully created!\n\n" +
                "You can check your account here: http://localhost:8080/api/account/" + user.getId() + "\n\n" +
                "Our support team is here to assist you. You can reach us at " + supportEmail + "\n\n" +
                "Thank you for choosing " + applicationName + "!\n\n" +
                "Warm regards,\nThe " + applicationName + " Team",accountUrl);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(user.getEmail());
        message.setSubject("Account Created Successfully");
        message.setText(body);

        try {
            mailSender.send(message);
        } catch (MailException e) {
            throw new EmailSendingException("Faild to send email: " + e.getMessage());
        }
    }





    }

