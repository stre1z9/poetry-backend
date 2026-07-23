package com.denis.poetrybackend.repository;

import com.denis.poetrybackend.entity.Poem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PoemRepository extends JpaRepository<Poem, Long> {

    Optional<Poem> findBySlug(String slug);

    List<Poem> findByPublishedTrueOrderByCreatedAtDesc();

}