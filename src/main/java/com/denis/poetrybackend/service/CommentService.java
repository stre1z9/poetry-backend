package com.denis.poetrybackend.service;

import com.denis.poetrybackend.dto.request.CommentRequest;
import com.denis.poetrybackend.dto.response.CommentResponse;

import java.util.List;

public interface CommentService {

    List<CommentResponse> findApprovedByPoem(String slug);

    CommentResponse create(String slug, CommentRequest request);

    List<CommentResponse> findAll();

    CommentResponse approve(Long id);

    void delete(Long id);

}
