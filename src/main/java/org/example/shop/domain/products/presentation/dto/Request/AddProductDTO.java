package org.example.shop.domain.products.presentation.dto.Request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class AddProductDTO {
    private String product;
    private String content;
    private Long stock;
    private Long price;
}
