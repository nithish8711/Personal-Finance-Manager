package com.backend.personal_finance_app.dto;

import lombok.Data;

@Data
public class UserUpdateRequest {
    private String username;
    private String password;
    private Boolean enabled;
}
