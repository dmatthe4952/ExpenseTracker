package com.trtechapp.services;

import java.util.List;

import org.springframework.stereotype.Component;
import com.trtechapp.model.AppUser;
import com.trtechapp.repository.UserRepository;

@Component
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;
    public AdminServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public List<AppUser> getAllUsers(){
        return userRepository.findAll();
    }

}
