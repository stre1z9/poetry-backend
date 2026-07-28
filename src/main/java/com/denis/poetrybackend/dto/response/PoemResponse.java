package com.denis.poetrybackend.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class PoemResponse {

    private Long id;

    private String title;

    private String slug;

    private String description;

    private String content;

    private boolean published;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
    private List<TagResponse> tags;
}