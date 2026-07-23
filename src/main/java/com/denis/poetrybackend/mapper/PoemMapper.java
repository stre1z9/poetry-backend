package com.denis.poetrybackend.mapper;

import com.denis.poetrybackend.dto.request.PoemRequest;
import com.denis.poetrybackend.dto.response.PoemResponse;
import com.denis.poetrybackend.entity.Poem;
import org.springframework.stereotype.Component;

@Component
public class PoemMapper {

    public Poem toEntity(PoemRequest request) {

        Poem poem = new Poem();

        poem.setTitle(request.getTitle());
        poem.setSlug(request.getSlug());
        poem.setDescription(request.getDescription());
        poem.setContent(request.getContent());
        poem.setPublished(request.isPublished());

        return poem;
    }

    public PoemResponse toResponse(Poem poem) {

        PoemResponse response = new PoemResponse();

        response.setId(poem.getId());
        response.setTitle(poem.getTitle());
        response.setSlug(poem.getSlug());
        response.setDescription(poem.getDescription());
        response.setContent(poem.getContent());
        response.setPublished(poem.isPublished());
        response.setCreatedAt(poem.getCreatedAt());
        response.setUpdatedAt(poem.getUpdatedAt());

        return response;
    }
    public void updateEntity(PoemRequest request, Poem poem) {

        poem.setTitle(request.getTitle());
        poem.setSlug(request.getSlug());
        poem.setDescription(request.getDescription());
        poem.setContent(request.getContent());
        poem.setPublished(request.isPublished());

    }

}