package com.denis.poetrybackend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommentRequest {

    @NotBlank(message = "Имя обязательно")
    @Size(max = 100, message = "Имя не должно превышать 100 символов")
    private String authorName;

    @NotBlank(message = "Комментарий не может быть пустым")
    @Size(max = 5000, message = "Комментарий не должен превышать 5000 символов")
    private String content;

}

