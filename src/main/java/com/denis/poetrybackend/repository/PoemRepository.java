package com.denis.poetrybackend.repository;

import com.denis.poetrybackend.entity.Poem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PoemRepository extends JpaRepository<Poem, Long> {
}