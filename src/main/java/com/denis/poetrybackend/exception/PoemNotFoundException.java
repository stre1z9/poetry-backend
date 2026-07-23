package com.denis.poetrybackend.exception;

public class PoemNotFoundException extends RuntimeException {

    public PoemNotFoundException(Long id) {
        super("Poem with id " + id + " not found");
    }

}