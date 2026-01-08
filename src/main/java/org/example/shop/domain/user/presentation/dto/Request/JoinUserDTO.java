package org.example.shop.domain.user.presentation.dto.Request;

import lombok.Builder;
import lombok.Getter;
import org.example.shop.global.auth.Role;

@Builder
@Getter
public class JoinUserDTO {
    private String name;
    private String username;
    private String password;
    private Role role;

    @Builder
    public JoinUserDTO(String name, String username, String password, Role role) {
        this.name = name;
        this.username = username;
        this.password = password;
        this.role = role;
    }
}
