package com.back.service;

import com.back.Dto.BookDto;
import com.back.Dto.BookReq;
import com.back.Entity.Book;
import com.back.Repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BookService {
    private final BookRepository bookRepository;

    @Transactional
    public BookDto postBook(BookReq req) {
        Book book = Book.builder()
                .title(req.title())
                .author(req.author())
                .price(req.price())
                .isbn(req.isbn())
                .build();
        Book savedBook = bookRepository.save(book);
        return BookDto.from(savedBook);

    }
}
