package com.back.global.exception;

public class BookNotFoundException extends CustomException{
    public BookNotFoundException(String message) {
        super(ErrorCode.BOOK_NOT_FOUND);
    }
}
