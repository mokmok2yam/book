package com.back.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.util.List;

@Entity
@Getter
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 30,nullable = false)
    private String title;
    @Column(length = 30,nullable = false)
    private String author;
    @Column(nullable = false)
    @Min(5)
    private Integer price;
    @Column(nullable = false,unique = true)
    private String isbn;
    @OneToMany(
            mappedBy = "book",
            cascade = {CascadeType.REMOVE},
            orphanRemoval = true
    )
    private List<Review> reviews;
}
