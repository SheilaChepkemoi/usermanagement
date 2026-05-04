package com.sheila.usermanagement.utils.responses;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.sheila.usermanagement.utils.enums.ErrorCode;
import com.sheila.usermanagement.utils.enums.ResponseType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Optional;

@Builder
@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class CustomResponse {

    private ResponseType responseType;
    private Object generatedId;
    private String generatedCode;
    private Object payLoad;
    private String exceptionClass;
    private String message;
    private ErrorCode errorCode;
    private Long messageTracker;

    private CustomResponse(ResponseType responseType,
                           Object generatedId,
                           String generatedCode,
                           Object payLoad,
                           String exceptionClass,
                           String message,
                           ErrorCode errorCode,
                           Long messageTracker) {
        this.messageTracker = messageTracker;
        this.generatedId = generatedId;
        this.generatedCode = generatedCode;
        this.payLoad = payLoad;
        this.message = message;
        this.errorCode = errorCode;
        this.exceptionClass = exceptionClass;
        this.responseType= Optional.ofNullable(responseType).orElse(ResponseType.SUCCESS);
    };
}
