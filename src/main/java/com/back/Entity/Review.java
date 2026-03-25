package com.back.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@Entity
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String content;
    @Min(1)
    @Max(5)
    private Integer rating;
    @ManyToOne(
            fetch = FetchType.LAZY
    )
    private Book book;


}
