package com.back.service;

import com.back.Dto.BookDto;
import com.back.Dto.BookListRes;
import com.back.Dto.BookReq;
import com.back.Entity.Book;
import com.back.Repository.BookRepository;
import com.back.global.exception.BookNotFoundException;
import com.back.global.exception.DuplicateIsbnException;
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
        if (bookRepository.existsByIsbn(req.isbn())) {
            throw new DuplicateIsbnException();
        }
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
    public List<BookListRes> findBooks() {
        List<Book> bookList=bookRepository.findAll();

        return bookList.stream()
                .map(BookListRes::from)
                .toList();
    }
    public BookDto findBook(long id){
        Book book = bookRepository.findById(id)
                .orElseThrow(()-> new BookNotFoundException());
        return BookDto.from(book);
    }

    @Transactional
    public BookDto updateBook(long id, BookReq req) {
        Book book = bookRepository.findById(id)
                .orElseThrow(()->new BookNotFoundException());
        book.updateAll(
                req.title(),
                req.author(),
                req.price(),
                req.isbn()
        );
        return BookDto.from(book);

    }
}
