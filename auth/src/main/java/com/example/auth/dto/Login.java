package com.example.auth.dto;

import lombok.Data;

public class Login {
    String username;
    String password;
    
    public String getUsername;

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
