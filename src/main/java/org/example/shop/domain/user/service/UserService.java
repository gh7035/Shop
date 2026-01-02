package org.example.shop.domain.user.service;

import lombok.RequiredArgsConstructor;
import org.example.shop.domain.user.dto.Request.JoinUserDTO;
import org.example.shop.domain.user.dto.Response.JoinSuccessDTO;
import org.example.shop.domain.user.entity.User;
import org.example.shop.domain.user.exception.DuplicateUserException;
import org.example.shop.global.auth.Role;
import org.example.shop.global.exception.UserNotFoundException;
import org.example.shop.domain.user.repository.UserRepository;
import org.hibernate.mapping.Join;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class UserService {

    private final UserRepository userRepository;
    BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();

    public JoinSuccessDTO join(JoinUserDTO data) { //회원가입 create
        if (userRepository.existsByUsername(data.getUsername())) {
            throw new DuplicateUserException();
        }
        User newUser = User.builder()
                .username(data.getUsername())
                .name(data.getName())
                .password(bCryptPasswordEncoder.encode(data.getPassword()))
                .role(Role.ROLE_USER)
                .build();
        userRepository.save(newUser);

        return JoinSuccessDTO.builder()
                .username(data.getUsername())
                .name(data.getName())
                .userId(newUser.getUserId())
                .build();
    }

    public User findByUserId(Long userId) { //read
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException());
    }
}
