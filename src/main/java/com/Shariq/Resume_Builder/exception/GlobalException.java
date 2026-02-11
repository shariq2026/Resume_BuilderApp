package com.Shariq.Resume_Builder.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.HashMap;
import java.util.Map;
@RestControllerAdvice
public class GlobalException {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException ex){
        Map<String,String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName=((FieldError)error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName,errorMessage);
        });
        Map<String,Object> response = new HashMap<>();
        response.put("message","validation failed");
        response.put("errors",errors);
        return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    @ExceptionHandler(ResourceExistsException.class)
    public ResponseEntity<Map<String,Object>> handleException(Exception ex){
        Map<String,Object> response = new HashMap<>();
        response.put("message","Resource exists");
        response.put("message",ex.getMessage());
        return  ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }
    @ExceptionHandler(ResourceExistsException.class)
    public ResponseEntity<Map<String,Object>> handleException(ResourceExistsException ex){
        Map<String,Object> response = new HashMap<>();
        response.put("message","Resource already exists");
        response.put("status",HttpStatus.CONFLICT);
        response.put("message",ex.getMessage());
        return  ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>>handlerGenericException(Exception ex){
        Map<String,Object> response = new HashMap<>();
        response.put("message","Something went wrong.Contact Administrator");
        response.put("error",ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
