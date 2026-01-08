package org.example.shop.domain.user.presentation.dto.Request;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class ViewUserDTO {
    private String username;
}
