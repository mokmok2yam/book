package com.back.Dto;

import com.back.Entity.Book;

public record BookListRes(
        Long id,
        String title,
        String author,
        Integer price,
        String isbn,
        Double ratingAvg
) { public static BookListRes from(Book book){
    return new BookListRes(
            book.getId(),
            book.getTitle(),
            book.getAuthor(),
            book.getPrice(),
            book.getIsbn(),
            book.reviewAvg()
    );
}
}
