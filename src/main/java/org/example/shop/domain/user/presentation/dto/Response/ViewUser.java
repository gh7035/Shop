package org.example.shop.domain.user.presentation.dto.Response;

import lombok.Builder;
import lombok.Getter;

@Getter

public class ViewUser {
    private long id;
    private String name;
    private String username;
    @Builder
    public ViewUser(long id, String name, String username) {
        this.id = id;
        this.name = name;
        this.username = username;
    }

}
