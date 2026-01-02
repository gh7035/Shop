package org.example.shop.domain.products.controller;

import lombok.RequiredArgsConstructor;
import org.example.shop.domain.products.dto.Request.AddProductDTO;
import org.example.shop.domain.products.dto.Response.AddProductResponseDTO;
import org.example.shop.domain.products.dto.Response.ViewProductDTO;
import org.example.shop.domain.products.entity.Product;
import org.example.shop.domain.products.service.ProductService;
import org.example.shop.domain.user.entity.User;
import org.example.shop.global.auth.CustomUserDetails;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductsController {

    private final ProductService productService;

    @PostMapping("/add") //create
    public AddProductResponseDTO add(@RequestBody AddProductDTO data, Authentication authentication) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        Product product = productService.addProduct(data, userDetails);
        return new AddProductResponseDTO(
                product.getProduct(),
                product.getContent(),
                product.getStock(),
                product.getPrice(),
                product.getId(),
                userDetails.getUsername()
        );
    }

    @GetMapping("/view/{productId}") //read
    public ViewProductDTO get(@PathVariable Long productId) {
        Product product = productService.viewProduct(productId);
        return new ViewProductDTO(product);
    }

    @GetMapping("/viewAll")
    public List<ViewProductDTO> getAll() {
        List<Product> products = productService.viewAllProducts();
        return products.stream()
                .map(ViewProductDTO::new)
                .toList();
    }

}
