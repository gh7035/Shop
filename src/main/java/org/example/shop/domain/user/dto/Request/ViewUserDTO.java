package org.example.shop.domain.user.dto.Request;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class ViewUserDTO {
    private String username;
}
