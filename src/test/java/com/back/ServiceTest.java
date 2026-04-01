package com.back;

import com.back.Dto.BookDto;
import com.back.Dto.BookReq;
import com.back.Entity.Book;
import com.back.Repository.BookRepository;
import com.back.service.BookService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.BDDMockito;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
public class ServiceTest {
    @InjectMocks//테스트 대상
    private BookService bookService;
    @Mock//의존성
    private BookRepository bookRepository;

    @Test
    @DisplayName("상품등록테스트")
    void t1()throws Exception{
        BookReq req = BookReq.builder()
                .title("제목")
                .price(1000)
                .author("작가")
                .isbn("1234")
                .build();
        Book savedBook = Book.builder()
                .id(1L)
                .title(req.title())
                .author(req.author())
                .price(req.price())
                .isbn(req.isbn())
                .build();
        BDDMockito.given(bookRepository.save(any(Book.class))).willReturn(savedBook);

        BookDto rst = bookService.postBook(req);
        assertThat(rst.title()).isEqualTo("제목");
        assertThat(rst.id()).isEqualTo(1L);
    }

    

}
