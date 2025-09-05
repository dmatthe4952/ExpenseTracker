package com.trtechapp.controller;

import org.springframework.web.bind.annotation.RestController;

import com.trtechapp.services.AdminService;

import java.util.List;
import com.trtechapp.model.AppUser;

import org.apache.tomcat.util.http.parser.Authorization;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/admin")
public class AdminController {

    private AdminService adminService;

    public AdminController(AdminService adminService){
        this.adminService = adminService;
    }

    @GetMapping("/users")
    public ResponseEntity<List<AppUser>> getAllUsers(Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(adminService.getAllUsers());
    }
    
}
