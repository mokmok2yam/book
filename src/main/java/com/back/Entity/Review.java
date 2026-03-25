package com.back.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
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

    public void bookConfirm(Book book){
        this.book=book;
        if (!book.getReviews().contains(this)) {
            book.getReviews().add(this);
        }
    }
}
