package com.back.service;

import com.back.Dto.BookDto;
import com.back.Dto.BookListRes;
import com.back.Dto.BookReq;
import com.back.Entity.Book;
import com.back.Repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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

    //책 다건 조회
    public List<BookListRes> findBoooks() {
        List<Book> bookList=bookRepository.findAll();

        return bookList.stream()
                .map((b)->new BookListRes(b.getId(),b.getTitle(),b.getAuthor(), b.getPrice(), b.getIsbn(),b.reviewAvg()))
                .toList();

    }
}
