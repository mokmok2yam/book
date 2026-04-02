package com.back.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@NoArgsConstructor
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 30,nullable = false)
    private String title;
    @Column(length = 30,nullable = false)
    private String author;
    @Column(nullable = false)
    @Min(0)
    private Integer price;
    @Column(nullable = false,unique = true)
    private String isbn;
    @OneToMany(
            mappedBy = "book",
            cascade = {CascadeType.REMOVE},
            orphanRemoval = true
    )
    private List<Review> reviews=new ArrayList<>();

    @Builder
    public Book(Long id, String title, String author, Integer price, String isbn) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
        this.isbn = isbn;
    }

    public double reviewAvg() {
        if(this.reviews.isEmpty()){
            return 0.0;
        }
        return this.reviews.stream()
                .mapToInt(Review::getRating)
                .average()
                .orElse(0.0);
    }
    public void updateAll(String title, String author, int price, String isbn){
        this.title=title;
        this.author=author;
        this.price=price;
        this.isbn=isbn;

    }
}
