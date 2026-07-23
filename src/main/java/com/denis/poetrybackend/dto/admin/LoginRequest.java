package com.denis.poetrybackend.dto.admin;


public record LoginRequest(

        String login,

        String password

) {}