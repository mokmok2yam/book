package com.back.Entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer score;

    private String content;

    private LocalDateTime localDateTime;

    @ManyToOne(
            fetch = FetchType.LAZY
    )
    private Book book;


}
