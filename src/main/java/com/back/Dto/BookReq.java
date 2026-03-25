package com.back.Dto;

public record BookReq(
        String title,
        String author,
        Integer price,
        String isbn
) {
}
