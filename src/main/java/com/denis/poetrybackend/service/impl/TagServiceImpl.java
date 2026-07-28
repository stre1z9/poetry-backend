package com.denis.poetrybackend.service.impl;

import com.denis.poetrybackend.entity.Tag;
import com.denis.poetrybackend.repository.TagRepository;
import com.denis.poetrybackend.service.TagService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TagServiceImpl implements TagService {

    private final TagRepository tagRepository;

    public TagServiceImpl(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    @Override
    public List<Tag> findAll() {
        return tagRepository.findAll();
    }

    @Override
    public Tag findBySlug(String slug) {
        return tagRepository.findBySlug(slug)
                .orElseThrow(() ->
                        new RuntimeException("Tag not found"));
    }

    @Override
    public Tag save(Tag tag) {
        return tagRepository.save(tag);
    }

}