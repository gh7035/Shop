package org.example.shop.domain.like.entity.repository;

import org.example.shop.domain.like.entity.Like;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LikeRepository extends JpaRepository<Like,Long> {
}
