package com.trtechapp.services;

import org.springframework.stereotype.Service;

import com.trtechapp.dto.AppUserDTO;
import com.trtechapp.dto.AuthDTO;
import com.trtechapp.dto.AuthResponseDTO;

@Service
public interface AuthService {

    public AuthResponseDTO registerUser(AppUserDTO appUserDto);
    public AuthResponseDTO loginUser(AuthDTO authDto);

}
