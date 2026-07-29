package com.denis.poetrybackend.mapper;

import com.denis.poetrybackend.dto.request.CommentRequest;
import com.denis.poetrybackend.dto.response.CommentResponse;
import com.denis.poetrybackend.entity.Comment;
import org.springframework.stereotype.Component;

@Component
public class CommentMapper {

    public Comment toEntity(CommentRequest request) {

        Comment comment = new Comment();

        comment.setAuthorName(request.getAuthorName());
        comment.setContent(request.getContent());

        return comment;
    }

    public CommentResponse toResponse(Comment comment) {

        CommentResponse response = new CommentResponse();

        response.setId(comment.getId());
        response.setAuthorName(comment.getAuthorName());
        response.setContent(comment.getContent());
        response.setCreatedAt(comment.getCreatedAt());

        return response;
    }

}

