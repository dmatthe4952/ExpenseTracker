package com.trtechapp.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.trtechapp.dto.AppUserDTO;
import com.trtechapp.dto.AuthDTO;
import com.trtechapp.dto.AuthResponseDTO;
import com.trtechapp.services.AuthService;


@RestController
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService = authService;
    }

    @PostMapping("/signup")
    public ResponseEntity<AuthResponseDTO> signup(@RequestBody AppUserDTO appUserDto ){
        AuthResponseDTO response = authService.registerUser(appUserDto);
        if ("success".equals(response.getMessage())){
            return ResponseEntity.ok().body(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> loginUser(@RequestBody AuthDTO authDto){
        AuthResponseDTO response = authService.loginUser(authDto);
        if ("success".equals(response.getMessage())){
            return ResponseEntity.ok().body(response);
        } else {
            return ResponseEntity.badRequest().body(response);        
        }
    }
}
