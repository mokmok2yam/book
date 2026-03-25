package com.back.Dto;

import com.back.Entity.Review;
import lombok.Builder;

@Builder
public record ReviewDto(
        Long id,
        String content,
        Integer rating
) {
    public static ReviewDto from(Review review){
        return ReviewDto.builder()
                .id(review.getId())
                .content(review.getContent())
                .rating(review.getRating())
                .build();
    }
}
