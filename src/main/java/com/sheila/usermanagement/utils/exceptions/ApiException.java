package com.sheila.usermanagement.utils.exceptions;

import com.sheila.usermanagement.utils.enums.ErrorCode;
import lombok.Data;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class ApiException extends RuntimeException{

    private final ErrorCode errorCode;

    public ApiException(String message, ErrorCode errorCode) {
        super(message);
        this.errorCode = errorCode;

    }
}
