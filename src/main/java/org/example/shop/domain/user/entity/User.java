package org.example.shop.domain.user.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.example.shop.domain.order.entity.Order;
import org.example.shop.domain.products.entity.Product;
import org.example.shop.global.auth.Role;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@Getter
public class User {
    @Id
    @Column(name = "user_id", unique = true, nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    private String name;
    private String username;
    @Column(length = 100)
    private String password;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Product> products = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Order> orders = new ArrayList<>();

    @Builder
    public User(String name,
                String username,
                String password,
                List<Product> products,
                List<Order> orders,
                Role role) {
        this.name = name;
        this.username = username;
        this.password = password;
        this.products = products;
        this.orders = orders;
        this.role = role;
    }
}
