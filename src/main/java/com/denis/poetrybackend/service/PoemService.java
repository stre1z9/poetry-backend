package com.denis.poetrybackend.service;

import com.denis.poetrybackend.dto.request.PoemRequest;
import com.denis.poetrybackend.dto.response.PoemResponse;

import java.util.List;

public interface PoemService {

    List<PoemResponse> findAll();

    PoemResponse findById(Long id);

    PoemResponse save(PoemRequest request);

    PoemResponse update(Long id, PoemRequest request);

    void delete(Long id);

}