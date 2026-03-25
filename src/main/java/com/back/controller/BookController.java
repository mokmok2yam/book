package com.back.controller;

import com.back.Dto.BookDto;
import com.back.Dto.BookReq;
import com.back.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {
    private BookService bookService;
    @GetMapping()
    public ResponseEntity<BookDto> postBook(@RequestBody BookReq req){
        BookDto book = bookService.postBook(req);
        return new ResponseEntity<>(book, HttpStatus.CREATED);
    }

}
