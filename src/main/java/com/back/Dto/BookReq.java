package com.back.Dto;

import lombok.Builder;

@Builder
public record BookReq(
        String title,
        String author,
        Integer price,
        String isbn
) {
}
