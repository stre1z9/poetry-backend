package com.denis.poetrybackend.exception;

public class PoemNotFoundException extends RuntimeException {

    public PoemNotFoundException(Long id) {
        super("Poem with id " + id + " not found");
    }
    public PoemNotFoundException(String slug) {
        super("Poem with slug '" + slug + "' not found");
    }
}