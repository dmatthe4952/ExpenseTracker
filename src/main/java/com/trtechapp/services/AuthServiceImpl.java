package com.trtechapp.services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.trtechapp.dto.AppUserDTO;
import com.trtechapp.dto.AuthDTO;
import com.trtechapp.dto.AuthResponseDTO;
import com.trtechapp.utils.JwtUtil;
import com.trtechapp.model.AppUser;
import com.trtechapp.model.Role;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(UserService userService, PasswordEncoder passwordEncoder,
        AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public AuthResponseDTO registerUser(AppUserDTO appUserDTO){
        if (userService.findByUsername(appUserDTO.getUsername()) != null){
            return new AuthResponseDTO(null, "User is already registered");
        } else {
            AppUser appUser = new AppUser();
            appUser.setFullName(appUserDTO.getFullName());
            appUser.setUsername(appUserDTO.getUsername());
            appUser.setEncryptedPassword(passwordEncoder.encode(appUserDTO.getPassword()));
            appUser.setRole(Role.USER);
            userService.saveUser(appUser);

            AuthDTO authDTO = new AuthDTO();
            authDTO.setUsername(appUserDTO.getUsername());
            authDTO.setPassword(appUserDTO.getPassword());

            return loginUser(authDTO);
        }
        
    }

    @Override
    public AuthResponseDTO loginUser(AuthDTO authDTO){
        try{
            authenticationManager
            .authenticate(new UsernamePasswordAuthenticationToken(
                authDTO.getUsername(), authDTO.getPassword()
                )
            );
            final String token = jwtUtil.generateToken(authDTO.getUsername());
            return new AuthResponseDTO(token, "success");
        } catch (BadCredentialsException e){
            return new AuthResponseDTO(null, "error: Invalid username or password.");
        }
    }
}
