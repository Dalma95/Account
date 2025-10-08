package com.example.Account.controller;

import com.example.Account.exception.EmailSendingException;
import com.example.Account.model.UserAccount;
import com.example.Account.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/account")
public class AccountController {

    @Autowired
    private UserService service;

   @PostMapping
    public ResponseEntity<UserAccount> createAccount(@Validated @RequestBody UserAccount user) throws EmailSendingException {
       service.createUser(user);
       return ResponseEntity.ok(user);
   }

   @GetMapping("/{id}")
    public ResponseEntity<UserAccount> getAccountById(@PathVariable UUID id){
       return service.getUserById(id)
               .map(ResponseEntity::ok)
               .orElse(ResponseEntity.notFound().build());
   }
}
