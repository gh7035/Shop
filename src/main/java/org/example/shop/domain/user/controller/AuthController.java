package org.example.shop.domain.user.controller;

import lombok.RequiredArgsConstructor;
import org.example.shop.domain.user.dto.Request.JoinUserDTO;
import org.example.shop.domain.user.dto.Response.JoinSuccessDTO;
import org.example.shop.domain.user.dto.Response.ViewUser;
import org.example.shop.domain.user.entity.User;
import org.example.shop.domain.user.service.UserService;
import org.hibernate.mapping.Join;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final UserService userService;

    @PostMapping("/sign-up")
    public ResponseEntity<JoinSuccessDTO> signup(@RequestBody JoinUserDTO data) {
        JoinSuccessDTO user = userService.join(data);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/view/{userId}")
    public ViewUser view(@PathVariable Long userId) {
        var user = userService.findByUserId(userId);
        return new ViewUser(
                user.getUserId(),
                user.getUsername(),
                user.getName()
        );
    }
}
