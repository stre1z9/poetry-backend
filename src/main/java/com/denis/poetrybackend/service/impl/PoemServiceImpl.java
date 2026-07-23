package com.denis.poetrybackend.service.impl;

import com.denis.poetrybackend.dto.request.PoemRequest;
import com.denis.poetrybackend.dto.response.PoemResponse;
import com.denis.poetrybackend.entity.Poem;
import com.denis.poetrybackend.exception.PoemNotFoundException;
import com.denis.poetrybackend.mapper.PoemMapper;
import com.denis.poetrybackend.repository.PoemRepository;
import com.denis.poetrybackend.service.PoemService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PoemServiceImpl implements PoemService {

    private final PoemRepository poemRepository;

    private final PoemMapper poemMapper;

    public PoemServiceImpl(PoemRepository poemRepository, PoemMapper poemMapper) {
        this.poemRepository = poemRepository;
        this.poemMapper = poemMapper;
    }

    @Override
    public Page<PoemResponse> findAll(Pageable pageable) {

        return poemRepository.findAll(pageable)
                .map(poemMapper::toResponse);

    }

    @Override
    public List<PoemResponse> findPublished() {

        return poemRepository
                .findByPublishedTrueOrderByCreatedAtDesc()
                .stream()
                .map(poemMapper::toResponse)
                .toList();

    }

    @Override
    public PoemResponse findBySlug(String slug) {

        Poem poem = poemRepository.findBySlug(slug)
                .orElseThrow(() ->
                        new RuntimeException("Poem not found"));

        return poemMapper.toResponse(poem);

    }

    @Override
    public PoemResponse findById(Long id) {

        Poem poem = poemRepository.findById(id)
                .orElseThrow(() -> new PoemNotFoundException(id));

        return poemMapper.toResponse(poem);
    }

    @Override
    public PoemResponse save(PoemRequest request) {

        Poem poem = poemMapper.toEntity(request);

        Poem savedPoem = poemRepository.save(poem);

        return poemMapper.toResponse(savedPoem);
    }
    @Override
    public PoemResponse update(Long id, PoemRequest request) {

        Poem poem = poemRepository.findById(id)
                .orElseThrow(() -> new PoemNotFoundException(id));

        poemMapper.updateEntity(request, poem);

        Poem updatedPoem = poemRepository.save(poem);

        return poemMapper.toResponse(updatedPoem);
    }
    @Override
    public void delete(Long id) {
        poemRepository.deleteById(id);
    }

}