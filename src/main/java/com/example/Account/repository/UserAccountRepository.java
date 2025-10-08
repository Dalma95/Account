package com.example.Account.repository;

import com.example.Account.model.UserAccount;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Repository
public class UserAccountRepository {

    private final Map<UUID, UserAccount> userAccounts = new HashMap<>();

    public UserAccount saveAccount(UserAccount user){
        userAccounts.put(user.getId(),user);
        return user;
    }

    public Optional<UserAccount> findById(UUID id){
        return Optional.ofNullable(userAccounts.get(id));
    }
}
