package org.example.shop.domain.products.exception;

import org.example.shop.global.exception.CustomException;
import org.example.shop.global.exception.ErrorCode;

public class DuplicateProductException extends CustomException {
    public DuplicateProductException() {
        super(ErrorCode.DUPLICATE_PRODUCT);
    }
}
