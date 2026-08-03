package com.eric.fleet_api_3.exception;

import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    //Map<String, String> is interface type. First String defines
    //type for the KEY, second is type for the DATA.
    //errors is variable name assigned to collection.
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        //This creates hashmap collection to store key value pairs
        // both key and value must be strings.
        Map<String, String> errors = new HashMap<>();

        List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors();
        for (FieldError error : fieldErrors) {
            /**
             * pulled info out of ^ "error" and put them into my
             * errors hashmap.
             * errors.put(key, value);
             * error.getField returns name of field that failed validation as String.
             *
              */
            errors.put(error.getField(), error.getDefaultMessage());

        }
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);





    }

}
