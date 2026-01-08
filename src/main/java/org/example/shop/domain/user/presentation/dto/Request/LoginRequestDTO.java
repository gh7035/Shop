package org.example.shop.domain.user.presentation.dto.Request;

import lombok.Getter;

@Getter
public class LoginRequestDTO {
    private String username;
    private String password;
}
