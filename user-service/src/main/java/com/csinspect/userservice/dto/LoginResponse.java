package com.csinspect.userservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponse {
    private String token;
    private String type = "Bearer";
    private Long id;
    private String name;
    private String email;
    private String steamName;
    private String steamProfile;

    public LoginResponse(String token, Long id, String name, String email, String steamName, String steamProfile) {
        this.token = token;
        this.id = id;
        this.name = name;
        this.email = email;
        this.steamName = steamName;
        this.steamProfile = steamProfile;
    }
}
