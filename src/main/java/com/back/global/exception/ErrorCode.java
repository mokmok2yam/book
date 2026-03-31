package com.back.global.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ErrorCode {
    BOOK_NOT_FOUND("404-1","관련된 도서를 찾을수 없습니다.");

    private final String errorCode;
    private final String message;
}
