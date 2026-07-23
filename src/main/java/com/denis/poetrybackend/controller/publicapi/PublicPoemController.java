package com.denis.poetrybackend.controller.publicapi;

import com.denis.poetrybackend.dto.response.PoemResponse;
import com.denis.poetrybackend.service.PoemService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/poems")
public class PublicPoemController {

    private final PoemService poemService;

    public PublicPoemController(PoemService poemService) {
        this.poemService = poemService;
    }

    @GetMapping
    public List<PoemResponse> getPublished() {

        return poemService.findPublished();

    }

    @GetMapping("/{slug}")
    public PoemResponse getBySlug(@PathVariable String slug) {

        return poemService.findBySlug(slug);
    }

}
