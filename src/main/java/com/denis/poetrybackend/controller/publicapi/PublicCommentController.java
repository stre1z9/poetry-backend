package com.denis.poetrybackend.controller.publicapi;

import com.denis.poetrybackend.dto.request.CommentRequest;
import com.denis.poetrybackend.dto.response.CommentResponse;
import com.denis.poetrybackend.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/poems/{slug}/comments")
public class PublicCommentController {

    private final CommentService commentService;

    public PublicCommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping
    public List<CommentResponse> findApproved(
            @PathVariable String slug
    ) {
        return commentService.findApprovedByPoem(slug);
    }

    @PostMapping
    public CommentResponse create(
            @PathVariable String slug,
            @Valid @RequestBody CommentRequest request
    ) {
        return commentService.create(slug, request);
    }

}
