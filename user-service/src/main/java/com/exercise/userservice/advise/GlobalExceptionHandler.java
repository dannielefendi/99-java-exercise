package com.exercise.userservice.advise;

import com.exercise.userservice.dto.ErrorDto;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.client.HttpClientErrorException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({
            ConstraintViolationException.class,
            HttpClientErrorException.class,
            MethodArgumentNotValidException.class
    })
    public ResponseEntity<ErrorDto> handleClientError(Exception e) {
        ErrorDto dto = new ErrorDto();
        dto.setResult(false);

        if (e instanceof MethodArgumentNotValidException manv) {
            dto.setMessage(manv.getBindingResult().getFieldError().getDefaultMessage());
        } else {
            dto.setMessage(e.getMessage());
        }

        return new ResponseEntity<>(dto, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto> handleServerError(Exception e) {
        ErrorDto dto = new ErrorDto();
        dto.setResult(false);
        dto.setMessage(e.getMessage());

        return new ResponseEntity<>(dto, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
