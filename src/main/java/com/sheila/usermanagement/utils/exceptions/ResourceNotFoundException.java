package com.sheila.usermanagement.utils.exceptions;

import com.sheila.usermanagement.utils.enums.ErrorCode;

public class ResourceNotFoundException extends ApiException{

    public ResourceNotFoundException(String message){
        super(message, ErrorCode.NOT_FOUND);
    }
}
