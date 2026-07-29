package com.denis.poetrybackend.repository;

import com.denis.poetrybackend.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByPoemIdAndApprovedTrueOrderByCreatedAtDesc(Long poemId);

    List<Comment> findAllByOrderByCreatedAtDesc();

}

