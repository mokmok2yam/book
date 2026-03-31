package com.back.global.exception;

public class BookNotFoundException extends CustomException{
    public BookNotFoundException() {
        super(ErrorCode.BOOK_NOT_FOUND);
    }
}
