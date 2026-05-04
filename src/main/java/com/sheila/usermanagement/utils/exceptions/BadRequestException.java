package com.sheila.usermanagement.utils.exceptions;

import com.sheila.usermanagement.utils.enums.ErrorCode;

public class BadRequestException extends ApiException{

    public BadRequestException(String message){
        super(message, ErrorCode.BAD_REQUEST);
    }
}
