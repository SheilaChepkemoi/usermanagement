package com.sheila.usermanagement.utils.exceptions;

import com.sheila.usermanagement.utils.enums.ErrorCode;

public class InternalServerErrorException extends ApiException{

    public InternalServerErrorException(String message){
        super(message, ErrorCode.INTERNAL_ERROR);
    }
}
