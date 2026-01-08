package org.example.shop.domain.order.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.shop.domain.order.presentation.dto.Request.BuyRequestDTO;
import org.example.shop.domain.order.entity.Order;
import org.example.shop.domain.order.entity.repository.OrderRepository;
import org.example.shop.domain.products.entity.Product;
import org.example.shop.domain.products.exception.ProductNotFoundExceptioin;
import org.example.shop.domain.products.entity.repository.ProductRepository;
import org.example.shop.domain.user.entity.User;
import org.example.shop.global.auth.CustomUserDetails;
import org.example.shop.global.exception.UserNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Transactional
    public Order buy(BuyRequestDTO data, CustomUserDetails auth) {

        User user = auth.getUser();

        Product product = productRepository.findById(data.getProductId()).orElseThrow(ProductNotFoundExceptioin::new);
        product.decreaseStock();
        Order order = Order.builder()
                .user(user)
                .product(product)
                .address(data.getAddress())
                .orderPrice(product.getPrice())
                .build();


        return orderRepository.save(order);
    }

    public Order view(Long orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow(UserNotFoundException::new);
        return order;
    }

}

