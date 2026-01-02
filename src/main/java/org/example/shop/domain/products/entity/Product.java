package org.example.shop.domain.products.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.example.shop.domain.user.entity.User;

@Entity
@Getter
@NoArgsConstructor
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long id;

    @Column(name = "product_name", nullable = false)
    private String product;

    @Column(length = 500)
    private String content;

    private Long stock;
    private Long price;

    @Column(name = "view_cnt")
    private Long viewCnt = 0L;

    @Column(name = "like_cnt")
    private Long likeCnt = 0L;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Builder
    public Product(String product, String content, Long stock, Long price, User user) {
        this.product = product;
        this.content = content;
        this.stock = stock;
        this.price = price;
        this.user = user;
    }

    public void increaseViewCnt() {
        this.viewCnt++;
    }

    public void decreaseStock() {
        this.stock--;
    }
}
