package com.back.Dto;

import com.back.Entity.Book;

import java.util.List;


public record BookDto(
        Long id,
        String title,
        String author,
        Integer price,
        String isbn,
        List<ReviewDto> reviews
) {
    // Record 내부에서도 정적 메서드로 변환 로직을 넣을 수 있습니다.
    public static BookDto from(Book book) {
        return new BookDto(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getPrice(),
                book.getIsbn(),
                book.getReviews().stream()
                        .map(ReviewDto::from)
                        .toList()
        );
    }
}