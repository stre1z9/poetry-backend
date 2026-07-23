package com.denis.poetrybackend.controller.admin;

import com.denis.poetrybackend.dto.request.PoemRequest;
import com.denis.poetrybackend.dto.response.PoemResponse;
import com.denis.poetrybackend.service.PoemService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/poems")
public class AdminPoemController {

    private final PoemService poemService;

    public AdminPoemController(PoemService poemService) {
        this.poemService = poemService;
    }

    @PostMapping
    public PoemResponse create(@Valid @RequestBody PoemRequest request) {
        return poemService.save(request);
    }

    @PutMapping("/{id}")
    public PoemResponse update(@PathVariable Long id,
                               @Valid @RequestBody PoemRequest request) {

        return poemService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {

        poemService.delete(id);
    }

    @GetMapping
    public Page<PoemResponse> getAll(Pageable pageable) {

        return poemService.findAll(pageable);

    }

    @GetMapping("/{id}")
    public PoemResponse getById(@PathVariable Long id) {

        return poemService.findById(id);
    }

}