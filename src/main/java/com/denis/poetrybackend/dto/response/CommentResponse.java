package com.denis.poetrybackend.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class CommentResponse {

    private Long id;

    private String authorName;

    private String content;

    private LocalDateTime createdAt;

}

