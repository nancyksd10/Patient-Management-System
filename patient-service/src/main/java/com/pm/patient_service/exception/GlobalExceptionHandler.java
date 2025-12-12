package com.pm.patient_service.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler  {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    // handles all the exception when we hit api and pass request, validated request

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException ex) {
        Map<String, String> mp = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(errors ->
                mp.put(errors.getField(), errors.getDefaultMessage()));
        return ResponseEntity.badRequest().body(mp);
    }
    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<Map<String, String>> handleEmailAlreadyExistsException(EmailAlreadyExistsException ex){
        log.debug("Email address already Exists");
        Map<String, String> mp = new HashMap<>();
        mp.put("message", ex.getMessage());
        return ResponseEntity.badRequest().body(mp);
    }
    @ExceptionHandler(PatientNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleIdAlreadyExistsException(PatientNotFoundException ex){
        log.debug("Patient with ID does not Exists");
        Map<String, String> mp = new HashMap<>();
        mp.put("message", ex.getMessage());
        return ResponseEntity.badRequest().body(mp);
    }
}
