package com.example.ebook.dto;

import jakarta.validation.constraints.NotBlank;

public class AuthDtos {
    public static class RegisterRequest {
        @NotBlank
        public String username;
        @NotBlank
        public String password;
        @NotBlank
        public String displayName;
    }

    public static class LoginRequest {
        @NotBlank
        public String username;
        @NotBlank
        public String password;
    }

    public static class MeResponse {
        public Long id;
        public String username;
        public String displayName;
    }
}
