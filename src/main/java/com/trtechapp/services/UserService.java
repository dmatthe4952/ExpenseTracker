package com.trtechapp.services;

import org.springframework.stereotype.Service;

import com.trtechapp.model.AppUser;

@Service
public interface UserService {
    AppUser saveUser(AppUser user);
    AppUser findByUsername(String username);
    AppUser findById(Long userId);
}
