package com.denis.poetrybackend.service.impl;

import com.denis.poetrybackend.dto.request.CommentRequest;
import com.denis.poetrybackend.dto.response.CommentResponse;
import com.denis.poetrybackend.entity.Comment;
import com.denis.poetrybackend.entity.Poem;
import com.denis.poetrybackend.mapper.CommentMapper;
import com.denis.poetrybackend.repository.CommentRepository;
import com.denis.poetrybackend.repository.PoemRepository;
import com.denis.poetrybackend.service.CommentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final PoemRepository poemRepository;
    private final CommentMapper commentMapper;

    public CommentServiceImpl(CommentRepository commentRepository, PoemRepository poemRepository, CommentMapper commentMapper) {
        this.commentRepository = commentRepository;
        this.poemRepository = poemRepository;
        this.commentMapper = commentMapper;
    }

    @Override
    public List<CommentResponse> findApprovedByPoem(String slug) {
        Poem poem = poemRepository.findBySlug(slug)
                .orElseThrow(() ->
                        new RuntimeException("Poem not found"));
        return commentRepository.findByPoemIdAndApprovedTrueOrderByCreatedAtDesc(
                        poem.getId()
                )
                .stream()
                .map(commentMapper::toResponse)
                .toList();
    }

    @Override
    public CommentResponse create(String slug, CommentRequest request) {
        Poem poem = poemRepository.findBySlug(slug)
                .orElseThrow(() ->
                        new RuntimeException("Poem not found"));
        Comment comment = commentMapper.toEntity(request);
        comment.setPoem(poem);
        Comment savedComment = commentRepository.save(comment);
        return commentMapper.toResponse(savedComment);
    }

    @Override
    public List<CommentResponse> findAll() {
        return commentRepository
                .findAllByOrderByCreatedAtDesc()
                .stream()
                .map(commentMapper::toResponse)
                .toList();
    }

    @Override
    public CommentResponse approve(Long id) {
        Comment comment =  commentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Comment not found"));

        comment.setApproved(true);
        Comment savedComment = commentRepository.save(comment);
        return  commentMapper.toResponse(savedComment);
    }

    @Override
    public void delete(Long id) {
        if (!commentRepository.existsById(id)) {
            throw new RuntimeException("Comment not found");
        }

        commentRepository.deleteById(id);
    }
}
