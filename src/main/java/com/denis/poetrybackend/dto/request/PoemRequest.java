package com.denis.poetrybackend.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PoemRequest {

    @NotBlank(message = "Название обязательно")
    private String title;

    @NotBlank(message = "Slug обязателен")
    private String slug;

    private String description;

    @NotBlank(message = "Текст стихотворения обязателен")
    private String content;

    private boolean published;
    private List<String> tags;
}