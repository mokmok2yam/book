package com.back.Dto;

public record BookListRes(
        Long id,
        String title,
        String author,
        Integer price,
        String isbn,
        Double ratingAvg
) {
}
