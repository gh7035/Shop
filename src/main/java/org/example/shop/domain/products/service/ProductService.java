package org.example.shop.domain.products.service;

import lombok.RequiredArgsConstructor;
import org.example.shop.domain.products.dto.Request.AddProductDTO;
import org.example.shop.domain.products.entity.Product;
import org.example.shop.domain.products.exception.DuplicateProductException;
import org.example.shop.domain.products.repository.ProductRepository;
import org.example.shop.domain.products.exception.ProductNotFoundExceptioin;
import org.example.shop.domain.user.entity.User;
import org.example.shop.global.auth.CustomUserDetails;
import org.example.shop.global.exception.UserNotFoundException;
import org.example.shop.domain.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public Product addProduct(AddProductDTO data, CustomUserDetails userDetails) { //create
        if(productRepository.existsByProduct(data.getProduct())) {
            throw new DuplicateProductException();
        }
//        if(!userRepository.existsByUsername(userDetails.getUser().getName())) { //userDetails에서 이미 검증을 거쳤음 중복검사임
//            throw new UserNotFoundException();
//        }
        Product product = Product.builder()
                .product(data.getProduct())
                .content(data.getContent())
                .stock(data.getStock())
                .price(data.getPrice())
                .user(userDetails.getUser())
                .build();

        return productRepository.save(product);
    }

    public Product viewProduct(Long data) { //read
        Product product = productRepository.findById(data).orElseThrow(
                () -> new ProductNotFoundExceptioin());
        product.increaseViewCnt();
        productRepository.save(product);

        return product;
    }

    public List<Product> viewAllProducts() {
        if(productRepository.findAll().isEmpty()) {
            throw new ProductNotFoundExceptioin();
        }
        return productRepository.findAll();
    }

}
