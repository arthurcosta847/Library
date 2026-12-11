package com.example.library.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BookRequest(
        @NotBlank(message = "The title cannot be blank") String title,
        @NotBlank(message = "The isbn cannot be blank") String isbn,
        @NotNull(message = "The publication year cannot be null") Integer publicationYear,
        Boolean available
) { }
