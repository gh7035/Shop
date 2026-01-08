package org.example.shop.domain.order.presentation;

import lombok.RequiredArgsConstructor;
import org.example.shop.domain.order.presentation.dto.Request.BuyRequestDTO;
import org.example.shop.domain.order.presentation.dto.Response.ViewOrderResponseDTO;
import org.example.shop.domain.order.entity.Order;
import org.example.shop.domain.order.service.OrderService;
import org.example.shop.global.auth.CustomUserDetails;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/buy") //creat 구매
    public ViewOrderResponseDTO buy(@RequestBody BuyRequestDTO data,
                                    @AuthenticationPrincipal CustomUserDetails userDetails) {
        Order order = orderService.buy(data, userDetails);
        return ViewOrderResponseDTO.from(order);
    }

    @GetMapping("/view/{orderId}")
    public ViewOrderResponseDTO view(@PathVariable Long orderId){
        Order order = orderService.view(orderId);
        return ViewOrderResponseDTO.from(order);
    }
}
