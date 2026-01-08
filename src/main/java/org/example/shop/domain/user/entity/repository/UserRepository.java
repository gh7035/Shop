package org.example.shop.domain.user.entity.repository;

import org.example.shop.domain.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    boolean existsByUsername(String username);

    boolean existsByUserId(long userId);

    Optional<Long> findByUserId(Long userId);

    Optional<User> findByUsername(String username);

    Optional<User> findIdByUsername(String username);


}