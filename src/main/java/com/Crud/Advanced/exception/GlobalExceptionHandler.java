package com.Crud.Advanced.exception;

import org.springframework.http.*;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.*;

@RestControllerAdvice  // @ControllerAdvice + @ResponseBody — poori app ka exceptions yahan handle honge
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex) {
        ErrorResponse error = new ErrorResponse(404, "Not Found", ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> fieldErrors = new LinkedHashMap<>();
        for (FieldError fe : ex.getBindingResult().getFieldErrors()) {
            fieldErrors.put(fe.getField(), fe.getDefaultMessage());
        }
        ErrorResponse error = new ErrorResponse(400, "Validation Failed",
                "Input fields invalid", fieldErrors);
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneral(Exception ex) {
        ErrorResponse error = new ErrorResponse(500, "Internal Server Error",
                ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}







// when we dont create the ErrorResponse class then we handle them like this---------


//    // Custom exception: Employee not found
//    @ExceptionHandler(ResourceNotFoundException.class)
//    public ResponseEntity<Map<String, Object>> handleNotFound(ResourceNotFoundException ex) {
//        Map<String, Object> error = new LinkedHashMap<>();
//        error.put("timestamp", LocalDateTime.now());
//        error.put("status", 404);
//        error.put("error", "Not Found");
//        error.put("message", ex.getMessage());
//        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
//    }
//
//    // Validation errors (@Valid fail hone par)
//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException ex) {
//        Map<String, Object> errors = new LinkedHashMap<>();
//        errors.put("timestamp", LocalDateTime.now());
//        errors.put("status", 400);
//
//        Map<String, String> fieldErrors = new LinkedHashMap<>();
//        for (FieldError fe : ex.getBindingResult().getFieldErrors()) {
//            fieldErrors.put(fe.getField(), fe.getDefaultMessage());
//        }
//        errors.put("errors", fieldErrors);
//        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
//    }
//
//    // Koi bhi unexpected exception
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<Map<String, Object>> handleGeneral(Exception ex) {
//        Map<String, Object> error = new LinkedHashMap<>();
//        error.put("timestamp", LocalDateTime.now());
//        error.put("status", 500);
//        error.put("message", "Internal Server Error: " + ex.getMessage());
//        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
//    }
//}