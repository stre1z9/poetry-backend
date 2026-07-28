package com.denis.poetrybackend.controller.admin;

import com.denis.poetrybackend.entity.Tag;
import com.denis.poetrybackend.service.TagService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/tags")
public class AdminTagController {

    private final TagService tagService;

    public AdminTagController(TagService tagService) {
        this.tagService = tagService;
    }

    @PostMapping
    public Tag create(@RequestBody Tag tag) {
        return tagService.save(tag);
    }
}