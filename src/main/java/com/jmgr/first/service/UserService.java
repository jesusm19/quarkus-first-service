package com.jmgr.first.service;

import com.jmgr.first.model.User;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class UserService {

    public User createUser(User user) {
        return user;
    }
}
