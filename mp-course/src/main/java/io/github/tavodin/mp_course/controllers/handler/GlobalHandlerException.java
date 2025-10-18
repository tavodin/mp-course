package io.github.tavodin.mp_course.controllers.handler;

import io.github.tavodin.mp_course.dto.errors.CustomError;
import io.github.tavodin.mp_course.dto.errors.FieldMessage;
import io.github.tavodin.mp_course.dto.errors.ValidationError;
import io.github.tavodin.mp_course.exceptions.BusinessException;
import io.github.tavodin.mp_course.exceptions.ResourceNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;
import java.util.List;

@ControllerAdvice
public class GlobalHandlerException {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<CustomError> handlerResourceNotFound(ResourceNotFoundException ex, HttpServletRequest req) {
        HttpStatus status = HttpStatus.NOT_FOUND;

        CustomError error = new CustomError(Instant.now(), status.value(), ex.getMessage(), req.getRequestURI());

        return ResponseEntity.status(status).body(error);
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<CustomError> handleBusiness(ResourceNotFoundException ex, HttpServletRequest req) {
        HttpStatus status = HttpStatus.CONFLICT;

        CustomError error = new CustomError(Instant.now(), status.value(), ex.getMessage(), req.getRequestURI());

        return ResponseEntity.status(status).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationError> handleBusiness(MethodArgumentNotValidException ex, HttpServletRequest req) {
        HttpStatus status = HttpStatus.UNPROCESSABLE_ENTITY;

        List<FieldMessage> errors = ex.getFieldErrors().stream()
                .map(error -> new FieldMessage(error.getField(), error.getDefaultMessage()))
                .toList();

        ValidationError error = new ValidationError(
                Instant.now(),
                status.value(),
                "Validation failed for one or more fields",
                req.getRequestURI(),
                errors);

        return ResponseEntity.status(status).body(error);
    }
}
