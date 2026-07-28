package com.denis.poetrybackend.service;

import com.denis.poetrybackend.dto.request.PoemRequest;
import com.denis.poetrybackend.dto.response.PoemResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PoemService {

    Page<PoemResponse> findAll(Pageable pageable);

    PoemResponse findById(Long id);

    PoemResponse findBySlug(String slug);

    PoemResponse save(PoemRequest request);

    PoemResponse update(Long id, PoemRequest request);

    List<PoemResponse> findPublished();

    List<PoemResponse> findByTag(String slug);

    void delete(Long id);

}