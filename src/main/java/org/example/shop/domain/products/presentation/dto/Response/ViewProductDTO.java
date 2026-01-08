package org.example.shop.domain.products.presentation.dto.Response;

import lombok.Builder;
import lombok.Getter;
import org.example.shop.domain.products.entity.Product;
import org.example.shop.domain.user.entity.User;

@Getter
public class ViewProductDTO {
    private String product;
    private String content;
    private Long stock;
    private Long price;
    private Long productId;
    private Long viewCnt;
    private Long likeCnt;

    public ViewProductDTO(Product product) {
        this.product = product.getProduct();
        this.content = product.getContent();
        this.stock = product.getStock();
        this.price = product.getPrice();
        this.productId = product.getId();
        this.viewCnt = product.getViewCnt();
        this.likeCnt = product.getLikeCnt();
    }


}
