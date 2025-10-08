package com.example.Account.service;

import com.example.Account.exception.EmailSendingException;
import com.example.Account.model.UserAccount;
import com.example.Account.repository.UserAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserAccountRepository repository;

    @Autowired
    private EmailService emailService;

    public UserAccount createUser(UserAccount user) throws EmailSendingException {
        user.setId(UUID.randomUUID());
        user.setCreatedAt(LocalDateTime.now());
        repository.saveAccount(user);
        emailService.sendEmail(user);
        return user;
    }

    public Optional<UserAccount> getUserById(UUID id){
        return repository.findById(id);
    }



}
