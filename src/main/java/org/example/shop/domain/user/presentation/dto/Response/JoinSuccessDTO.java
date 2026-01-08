package org.example.shop.domain.user.presentation.dto.Response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class JoinSuccessDTO {
    private String name;
    private String username;
    private Long userId;
}
