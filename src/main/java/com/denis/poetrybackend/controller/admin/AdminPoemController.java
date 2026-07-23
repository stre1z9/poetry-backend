package com.denis.poetrybackend.controller.admin;

import com.denis.poetrybackend.dto.request.PoemRequest;
import com.denis.poetrybackend.dto.response.PoemResponse;
import com.denis.poetrybackend.service.PoemService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/poems")
public class PoemController {

    private final PoemService poemService;

    public PoemController(PoemService poemService) {
        this.poemService = poemService;
    }
    @GetMapping
    public Page<PoemResponse> getAllPoems(Pageable pageable) {
        return poemService.findAll(pageable);
    }

    @GetMapping("/{id}")
    public PoemResponse getPoemById(@PathVariable Long id) {
        return poemService.findById(id);
    }

    @PostMapping
    public PoemResponse createPoem(@Valid @RequestBody PoemRequest request) {
        return poemService.save(request);
    }

    @PutMapping("/{id}")
    public PoemResponse updatePoem(@PathVariable Long id,
                                   @Valid @RequestBody PoemRequest request) {

        return poemService.update(id, request);

    }

    @DeleteMapping("/{id}")
    public void deletePoem(@PathVariable Long id) {
        poemService.delete(id);
    }

}