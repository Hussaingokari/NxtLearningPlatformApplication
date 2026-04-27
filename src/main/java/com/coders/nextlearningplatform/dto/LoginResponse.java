package com.coders.nextlearningplatform.dto;

public class LoginResponse {

    private String token;
    private long userid;
    private String email;
    private String role;

    public LoginResponse() {}

    public LoginResponse(String token, long userid, String email, String role) {
        this.token = token;
        this.userid = userid;
        this.email = email;
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public long getUserid() {
        return userid;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }
}
