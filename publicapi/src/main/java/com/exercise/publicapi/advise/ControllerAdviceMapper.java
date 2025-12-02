package com.exercise.publicapi.advise;

import com.exercise.publicapi.dto.ErrorDto;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.client.HttpClientErrorException;

@ControllerAdvice
public class ControllerAdviceMapper {

    @ExceptionHandler({
            ConstraintViolationException.class,
            HttpClientErrorException.class,
            MethodArgumentNotValidException.class
    })
    public ResponseEntity<ErrorDto> handleClientException(Exception e) {

        ErrorDto dto = new ErrorDto();
        dto.setResult(false);

        if (e instanceof MethodArgumentNotValidException manv) {
            var fieldError = manv.getBindingResult().getFieldError();
            String msg = fieldError != null ? fieldError.getDefaultMessage() : "Invalid request data";
            dto.setMessage(msg);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(dto);
        }

        if (e instanceof ConstraintViolationException cve) {
            dto.setMessage(cve.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(dto);
        }

        if (e instanceof HttpClientErrorException hce) {
            dto.setMessage(hce.getStatusText());
            return ResponseEntity.status(hce.getStatusCode()).body(dto);
        }

        dto.setMessage("Bad request");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(dto);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto> handleGeneralException(Exception e) {

        ErrorDto dto = new ErrorDto();
        dto.setResult(false);
        dto.setMessage("Internal server error");

        e.printStackTrace();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(dto);
    }
}
