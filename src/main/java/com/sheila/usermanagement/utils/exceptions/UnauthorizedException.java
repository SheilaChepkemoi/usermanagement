package com.sheila.usermanagement.utils.exceptions;

import com.sheila.usermanagement.utils.enums.ErrorCode;

public class UnauthorizedException extends ApiException{

    public UnauthorizedException(String message){
        super(message, ErrorCode.UNAUTHORIZED);
    }
}
