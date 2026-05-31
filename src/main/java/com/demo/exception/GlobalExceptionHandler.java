package com.demo.exception;

import com.demo.dto.ErrorResponse;
import com.demo.exception.HighRiskException;
import com.demo.exception.InvalidAddressException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HighRiskException.class)
    public ResponseEntity<ErrorResponse> handleHighRisk(
            HighRiskException ex
    ) {

        return new ResponseEntity<>(
                new ErrorResponse(
                        400,
                        ex.getMessage()
                ),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(InvalidAddressException.class)
    public ResponseEntity<ErrorResponse> handleInvalidAddress(
            InvalidAddressException ex
    ) {

        return new ResponseEntity<>(
                new ErrorResponse(
                        400,
                        ex.getMessage()
                ),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgument(
            IllegalArgumentException ex
    ) {

        return new ResponseEntity<>(
                new ErrorResponse(
                        400,
                        ex.getMessage()
                ),
                HttpStatus.BAD_REQUEST
        );
    }
}