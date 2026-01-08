package org.example.shop.domain.products.presentation.dto.Response;

import lombok.Builder;
import lombok.Getter;

@Getter
public class AddProductResponseDTO {
    private String product;
    private String content;
    private Long stock;
    private Long price;
    private Long productId;
    private String seller;


    @Builder
    public AddProductResponseDTO(String product, String content, Long stock, Long price, Long productId, String seller) {
        this.product = product;
        this.content = content;
        this.stock = stock;
        this.price = price;
        this.productId = productId;
        this.seller = seller;

    }
}
