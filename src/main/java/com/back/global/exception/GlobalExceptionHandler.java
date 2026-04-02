package com.back.global.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<ErrorResDto> handleBookNotFoundException(BookNotFoundException e){
       ErrorResDto errorDto= ErrorResDto.res(e);
        return new ResponseEntity<>(errorDto, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(DuplicateIsbnException.class)
    public ResponseEntity<ErrorResDto> DuplicateIsbnException(DuplicateIsbnException e){
        ErrorResDto dto =ErrorResDto.res(e);
        return new ResponseEntity<>(dto,HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResDto> MethodArgumentNotValidException(MethodArgumentNotValidException e){
        String message = e.getBindingResult().getFieldErrors()
                .stream()
                .findFirst()
                .map(error->error.getDefaultMessage())
                .orElse("잘못된 요청입니다.");
        ErrorResDto dto = ErrorResDto.res("400-1",message);
        return new ResponseEntity<>(dto,HttpStatus.BAD_REQUEST);
    }
}
