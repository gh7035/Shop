package org.example.shop.domain.user.exception;

import org.example.shop.global.exception.CustomException;
import org.example.shop.global.exception.ErrorCode;

public class DuplicateUserException extends CustomException {
    public DuplicateUserException() {
        super(ErrorCode.DUPLICATE_USER, ErrorCode.DUPLICATE_USER.getMessage());
    }
}