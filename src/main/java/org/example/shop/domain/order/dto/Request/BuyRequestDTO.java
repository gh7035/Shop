package org.example.shop.domain.order.dto.Request;

import lombok.Getter;

@Getter
public class BuyRequestDTO {
    private Long productId;
    private String address;
}