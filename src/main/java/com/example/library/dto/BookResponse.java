package com.example.library.dto;

public record BookResponse(
        Long id,
        String title,
        String isbn,
        Integer publicationYear,
        Boolean available
) { }
