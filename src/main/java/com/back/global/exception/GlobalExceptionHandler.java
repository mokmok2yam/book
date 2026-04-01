package com.back.global.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<ErrorResDto> handleBookNotFoundException(BookNotFoundException e){
       ErrorResDto errorDto= ErrorResDto.res(e);
        return new ResponseEntity<>(errorDto, HttpStatus.NOT_FOUND);
    }
}
