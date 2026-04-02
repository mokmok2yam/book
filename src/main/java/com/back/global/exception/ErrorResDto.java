package com.back.global.exception;


public record ErrorResDto(
        String errorCode,
        String message
) {
    public static ErrorResDto res(CustomException e){
        return new ErrorResDto(e.getErrorCode().getErrorCode(), e.getMessage());
    }
    public static ErrorResDto res(String errorCode,String message){
        return new ErrorResDto(errorCode, message);
    }
}
