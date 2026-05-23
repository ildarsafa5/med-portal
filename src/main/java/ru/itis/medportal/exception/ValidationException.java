package ru.itis.medportal.exception;


import org.springframework.http.HttpStatus;

public class ValidationException extends ServiceException {
    
    public ValidationException(String message) {
        super(message, HttpStatus.BAD_REQUEST);
    }

}
