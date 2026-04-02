package com.back.controller;

import com.back.Dto.BookDto;
import com.back.Dto.BookListRes;
import com.back.Dto.BookReq;
import com.back.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;
    @PostMapping()
    public ResponseEntity<BookDto> postBook(@RequestBody @Valid BookReq req){
        BookDto book = bookService.postBook(req);
        return new ResponseEntity<>(book, HttpStatus.CREATED);
    }
    //책전체보기
    @GetMapping()
    public ResponseEntity<List<BookListRes>> findBooks(){
        return new ResponseEntity<>(bookService.findBooks(),HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<BookDto> findBook(
            @PathVariable long id
    ){
        return new ResponseEntity<>(bookService.findBook(id),HttpStatus.OK);
    }

    //책 등록 수정하기
    @PutMapping("/{id}")
    public ResponseEntity<BookDto> updateBook(
            @PathVariable long  id,
            @RequestBody @Valid BookReq req
    ){
        BookDto updateBook = bookService.updateBook(id,req);
        return new ResponseEntity<>(updateBook,HttpStatus.CREATED);
    }

}
