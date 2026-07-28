package com.denis.poetrybackend.mapper;

import com.denis.poetrybackend.dto.request.PoemRequest;
import com.denis.poetrybackend.dto.response.PoemResponse;
import com.denis.poetrybackend.dto.response.TagResponse;
import com.denis.poetrybackend.entity.Poem;
import com.denis.poetrybackend.entity.Tag;
import com.denis.poetrybackend.repository.TagRepository;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class PoemMapper {

    private final TagRepository tagRepository;

    public PoemMapper(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    public Poem toEntity(PoemRequest request) {

        Poem poem = new Poem();

        poem.setTitle(request.getTitle());
        poem.setSlug(request.getSlug());
        poem.setDescription(request.getDescription());
        poem.setContent(request.getContent());
        poem.setPublished(request.isPublished());

        poem.setTags(resolveTags(request.getTags()));

        return poem;
    }

    public PoemResponse toResponse(Poem poem) {

        PoemResponse response = new PoemResponse();

        response.setId(poem.getId());
        response.setTitle(poem.getTitle());
        response.setSlug(poem.getSlug());
        response.setDescription(poem.getDescription());
        response.setContent(poem.getContent());
        response.setPublished(poem.isPublished());
        response.setCreatedAt(poem.getCreatedAt());
        response.setUpdatedAt(poem.getUpdatedAt());

        response.setTags(
                poem.getTags()
                        .stream()
                        .map(this::toTagResponse)
                        .toList()
        );

        return response;
    }

    public void updateEntity(PoemRequest request, Poem poem) {

        poem.setTitle(request.getTitle());
        poem.setSlug(request.getSlug());
        poem.setDescription(request.getDescription());
        poem.setContent(request.getContent());
        poem.setPublished(request.isPublished());

        poem.setTags(resolveTags(request.getTags()));
    }

    private Set<Tag> resolveTags(List<String> tagSlugs) {

        if (tagSlugs == null || tagSlugs.isEmpty()) {
            return new HashSet<>();
        }

        return new HashSet<>(
                tagSlugs.stream()
                        .map(slug -> tagRepository.findBySlug(slug)
                                .orElseThrow(() ->
                                        new RuntimeException(
                                                "Tag not found: " + slug
                                        )
                                )
                        )
                        .toList()
        );
    }

    private TagResponse toTagResponse(Tag tag) {

        TagResponse response = new TagResponse();

        response.setId(tag.getId());
        response.setName(tag.getName());
        response.setSlug(tag.getSlug());

        return response;
    }
}
