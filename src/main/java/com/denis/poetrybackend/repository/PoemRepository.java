package com.denis.poetrybackend.repository;

import com.denis.poetrybackend.entity.Poem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PoemRepository extends JpaRepository<Poem, Long> {

    Optional<Poem> findBySlug(String slug);

    List<Poem> findByPublishedTrueOrderByCreatedAtDesc();

    List<Poem> findByTagsSlugAndPublishedTrueOrderByCreatedAtDesc(String slug);

    @Query("""
    SELECT DISTINCT p
    FROM Poem p
    LEFT JOIN FETCH p.tags
    WHERE p.slug = :slug
""")
    Optional<Poem> findBySlugWithTags(@Param("slug") String slug);

    @Query("""
    SELECT DISTINCT p
    FROM Poem p
    LEFT JOIN FETCH p.tags
    WHERE p.published = true
      AND EXISTS (
          SELECT 1
          FROM p.tags t
          WHERE t.slug = :slug
      )
    ORDER BY p.createdAt DESC
""")
    List<Poem> findPublishedByTag(@Param("slug") String slug);

    @Query("""
    SELECT DISTINCT p
    FROM Poem p
    LEFT JOIN FETCH p.tags
    WHERE p.published = true
    ORDER BY p.createdAt DESC
""")
    List<Poem> findAllPublishedWithTags();

    @Query("""
    SELECT DISTINCT p
    FROM Poem p
    LEFT JOIN FETCH p.tags
""")
    List<Poem> findAllWithTags();

    @Query("""
    SELECT DISTINCT p
    FROM Poem p
    LEFT JOIN FETCH p.tags
    WHERE p.id IN :ids
""")
    List<Poem> findAllWithTagsByIds(@Param("ids") List<Long> ids);

    @Query("""
    SELECT DISTINCT p
    FROM Poem p
    LEFT JOIN FETCH p.tags
    WHERE p.id = :id
""")
    Optional<Poem> findByIdWithTags(@Param("id") Long id);
}