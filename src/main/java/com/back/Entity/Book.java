package com.back.Entity;

import jakarta.persistence.*;
import lombok.Getter;

import java.util.List;

@Entity
@Getter
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 30)
    private String title;
    @Column(length = 30)
    private String author;
    @OneToMany(
            mappedBy = "book",
            cascade = {CascadeType.REMOVE},
            orphanRemoval = true
    )
    private List<Review> reviews;
}
