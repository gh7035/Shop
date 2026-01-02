package org.example.shop.domain.products.exception;

import org.example.shop.global.exception.CustomException;
import org.example.shop.global.exception.ErrorCode;

public class ProductNotFoundExceptioin extends CustomException {
    public ProductNotFoundExceptioin() {
        super(ErrorCode.PRODUCT_NOTFOUND);
    }
}