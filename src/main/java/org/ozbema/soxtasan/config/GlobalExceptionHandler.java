package org.ozbema.soxtasan.config;

import lombok.extern.slf4j.Slf4j;
import org.ozbema.soxtasan.core.exceptions.BaseException;
import org.ozbema.soxtasan.utils.ApiErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BaseException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiErrorResponse coreExceptionHandler(BaseException ex) {
        String userMessage = ex.getUserMessage();
        if (userMessage == null) {
            userMessage = "Bad request";
        }
        log.warn("CORE_ERROR: {}", ex.getMessage());
        return new ApiErrorResponse(userMessage);
    }

    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentNotValidException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiErrorResponse jsonExceptionHandler(Exception ex) {
        log.warn("INVALID_JSON_ERROR: {}", ex.getMessage());
        return new ApiErrorResponse("Invalid json");
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiErrorResponse globalExceptionHandler(Exception ex) {
        log.error("CRITICAL_SERVER_ERROR: {}", ex.getMessage());
        return new ApiErrorResponse("Internal server error");
    }
}
