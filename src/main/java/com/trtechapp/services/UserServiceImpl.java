package com.trtechapp.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.trtechapp.model.AppUser;
import com.trtechapp.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private final UserRepository appUserRepository;

    public UserServiceImpl(UserRepository userRepository){
        this.appUserRepository = userRepository;
    }

    @Override
    public AppUser  saveUser(AppUser user){
        appUserRepository.save(user);
        return user;
    }

    @Override
    public AppUser findByUsername(String username){
        return appUserRepository.findByUsername(username).orElse(null);
    }

    @Override
    public AppUser findById(Long userId) {
        return appUserRepository.findById(userId).orElse(null);
    }

}
