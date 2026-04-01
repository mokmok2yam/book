package com.back.global.initData;

import com.back.Entity.Book;
import com.back.Repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@RequiredArgsConstructor
public class InitData implements ApplicationRunner {

    private final BookRepository bookRepository;

    @Override
    @Transactional
    public void run(ApplicationArguments args) throws Exception {
        if (bookRepository.count() == 0) {
            bookRepository.saveAll(
                    List.of(
                            Book.builder().title("제목1").author("작가1").price(10000).isbn("12345").build(),
                            Book.builder().title("제목2").author("작가2").price(15000).isbn("12346").build()
                    )
            );
        }
    }
}