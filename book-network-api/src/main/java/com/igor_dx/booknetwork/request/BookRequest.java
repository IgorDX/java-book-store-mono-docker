package com.igor_dx.booknetwork.request;

import jakarta.validation.constraints.NotBlank;


public record BookRequest(
    Long id,
    @NotBlank
    String title,
    String authorName,
    String isbn,
    String synopsis,
    boolean shareable
) {
}
