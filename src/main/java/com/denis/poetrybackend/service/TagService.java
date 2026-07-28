package com.denis.poetrybackend.service;

import com.denis.poetrybackend.entity.Tag;

import java.util.List;

public interface TagService {

    List<Tag> findAll();

    Tag findBySlug(String slug);

    Tag save(Tag tag);

}