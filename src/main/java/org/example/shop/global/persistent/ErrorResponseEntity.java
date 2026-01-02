package org.example.shop.global.persistent;

import lombok.Builder;
import lombok.Data;
import org.example.shop.global.exception.ErrorCode;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@Data
public class ErrorResponseEntity {
    private ErrorCode errorCode;
    private String message;

//    public static ResponseEntity<ErrorResponseEntity> toResponseEntity(ErrorCode e) {
//        return ;
//    }

    public ErrorResponseEntity(ErrorCode e) {
        this.errorCode = e;
        this.message = e.getMessage();
    }
}
