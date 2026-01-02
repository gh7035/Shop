package org.example.shop.global.exception;

public class UserNotFoundException extends CustomException {
    public UserNotFoundException() {
        super(ErrorCode.USER_NOTFOUND);
    }
}
