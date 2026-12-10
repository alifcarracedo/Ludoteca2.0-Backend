package com.ccsw.ludoteca_2_backend.auth;

public class AuthResponseDto {

    private String token;
    private String role;
    private String username;

    public AuthResponseDto(String token, String role, String username) {
        this.token = token;
        this.role = role;
        this.username = username;
    }

    public String getToken() {
        return token;
    }

    public String getRole() {
        return role;
    }

    public String getUsername() {
        return username;
    }
}
