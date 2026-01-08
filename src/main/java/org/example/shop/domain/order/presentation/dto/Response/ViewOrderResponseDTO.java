package org.example.shop.domain.order.presentation.dto.Response;

import org.example.shop.domain.order.entity.Order;

public class ViewOrderResponseDTO {
    private Long orderId;
    private Long productId;
    private Long userId;
    private Long price;
    private Long orderPrice;
    private String address;


    private ViewOrderResponseDTO(Order order) {
        this.orderId = order.getId();
        this.userId = order.getUser().getUserId();
        this.productId = order.getProduct().getId();
        this.orderPrice = order.getOrderPrice();
        this.address = order.getAddress();
    }

    public static ViewOrderResponseDTO from(Order order) {
        return new ViewOrderResponseDTO(order);
    }
}
