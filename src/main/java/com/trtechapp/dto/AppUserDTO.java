package com.trtechapp.dto;

import lombok.Data;

@Data
public class AppUserDTO{

    String fullName;
    String username;
    String password;

    public String toString(){
        return "User: " + fullName + ", " + username + ", " + password;
    }

}
