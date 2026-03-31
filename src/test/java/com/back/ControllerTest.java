package com.back;

import com.back.Dto.BookDto;
import com.back.Dto.BookReq;
import com.back.controller.BookController;
import com.back.service.BookService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.BDDMockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(BookController.class)//컨트롤러 관련 빈만 로드
public class ControllerTest {
    @Autowired
    private MockMvc mockMvc; //Http보낼 도구
    @MockitoBean //컨트롤러가 의존하는 가짜 객체
    private BookService  bookService;
    @Autowired
    private ObjectMapper objectMapper; //객체를 json으로 변환

    @Test
    @DisplayName("도서 등록 API 호출 테스트")
    void t1() throws Exception{
        BookReq req = BookReq.builder()
                .title("제목")
                .author("작가")
                .price(10000)
                .isbn("1234")
                .build();
        BookDto res = new BookDto(1L,"제목","작가",10000,"1234", List.of());
        BDDMockito.given(bookService.postBook(any(BookReq.class))).willReturn(res);
        mockMvc.perform(post("/api/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.title").value("제목"))
                .andDo(print());
    }

}
