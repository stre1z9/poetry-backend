package com.denis.poetrybackend.controller;

import com.denis.poetrybackend.dto.response.PoemResponse;
import com.denis.poetrybackend.entity.Tag;
import com.denis.poetrybackend.service.PoemService;
import com.denis.poetrybackend.service.TagService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tags")
public class PublicTagController {

    private final TagService tagService;
    private final PoemService poemService;

    public PublicTagController(TagService tagService, PoemService poemService) {
        this.tagService = tagService;
        this.poemService = poemService;
    }

    @GetMapping
    public List<Tag> findAll() {
        return tagService.findAll();
    }

    @GetMapping("/{slug}")
    public Tag findBySlug(@PathVariable String slug) {
        return tagService.findBySlug(slug);
    }

    @GetMapping("/{slug}/poems")
    public List<PoemResponse> findPoemsByTag(
            @PathVariable String slug
    ) {
        return poemService.findByTag(slug);
    }
}