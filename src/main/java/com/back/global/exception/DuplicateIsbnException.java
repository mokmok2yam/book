package com.back.global.exception;

public class DuplicateIsbnException extends CustomException{
    public DuplicateIsbnException () {
        super(ErrorCode.DUPLICATE_ISBN);
    }
}
