package com.back.Dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record BookReq(
        @Size(max = 30,message = "제목은 30자를 넘길수 없습니다.")
        @NotBlank(message = "제목은 없을수 없습니다.")
        String title,
        @Size(max = 30,message = "작가은 30자를 넘길수 없습니다.")
        @NotBlank(message = "작가은 없을수 없습니다.")
        String author,
        @Min(value = 0,message = "가격은 0원 이상입니다.")
        @NotNull(message = "가격은 없을수 없습니다.")
        Integer price,
        @NotBlank(message = "isbn은 존재하지않을 수 없습니다.")
        String isbn
) {
}
