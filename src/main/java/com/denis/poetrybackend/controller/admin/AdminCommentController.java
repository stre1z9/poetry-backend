package com.denis.poetrybackend.controller.admin;

import com.denis.poetrybackend.dto.response.CommentResponse;
import com.denis.poetrybackend.service.CommentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/comments")
public class AdminCommentController {

    private final CommentService commentService;

    public AdminCommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping
    public List<CommentResponse> findAll() {
        return commentService.findAll();
    }

    @PatchMapping("/{id}/approve")
    public CommentResponse approve(@PathVariable Long id) {
        return commentService.approve(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        commentService.delete(id);
    }
}
