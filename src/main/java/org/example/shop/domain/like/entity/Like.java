package org.example.shop.domain.like.entity;

import jakarta.persistence.*;
import org.example.shop.domain.products.entity.Product;
import org.example.shop.domain.user.entity.User;

@Entity
public class Like {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;



}
