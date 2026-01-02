package org.example.shop.global.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.net.http.HttpTimeoutException;

@Getter
@AllArgsConstructor
public enum ErrorCode {

    DUPLICATE_USER(HttpStatus.BAD_REQUEST, "이미 존재하는 사용자입니다."),
    USER_NOTFOUND(HttpStatus.NOT_FOUND, "사용자가 존재하지 않습니다."),
    DUPLICATE_PRODUCT(HttpStatus.BAD_REQUEST, "이미 존재하는 상품입니다."),
    PRODUCT_NOTFOUND(HttpStatus.NOT_FOUND, "상품이 존재하지 않습니다.");

    private final HttpStatus status;
    private final String message;
}
