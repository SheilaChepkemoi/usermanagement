package com.sheila.usermanagement.utils.exceptions;


import com.sheila.usermanagement.utils.enums.ErrorCode;
import com.sheila.usermanagement.utils.enums.ResponseType;
import com.sheila.usermanagement.utils.responses.CustomResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<CustomResponse> handleApiException(ApiException ex) {

        long tracker = System.currentTimeMillis();

        CustomResponse response = CustomResponse.builder()
                .errorCode(ex.getErrorCode())
                .exceptionClass(ex.getClass().getSimpleName())
                .message(ex.getMessage())
                .messageTracker(tracker)
                .responseType(ResponseType.valueOf("ERROR"))
                .build();

        return new ResponseEntity<>(
                response,
                ex.getErrorCode().getStatus()
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<CustomResponse> handleValidationErrors(MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );

        CustomResponse response = CustomResponse.builder()
                .responseType(ResponseType.ERROR)
                .errorCode(ErrorCode.BAD_REQUEST)
                .message("Validation failed")
                .payLoad(errors)
                .exceptionClass(ex.getClass().getSimpleName())
                .messageTracker(System.currentTimeMillis())
                .build();

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<CustomResponse> handleGeneral(Exception ex) {

        long tracker = System.currentTimeMillis();

        CustomResponse response = CustomResponse.builder()
                .errorCode(ErrorCode.INTERNAL_ERROR)
                .exceptionClass(ex.getClass().getSimpleName())
                .message(ex.getMessage())
                .messageTracker(tracker)
                .responseType(ResponseType.valueOf("ERROR"))
                .build();

        return ResponseEntity.internalServerError().body(response);
    }
}
