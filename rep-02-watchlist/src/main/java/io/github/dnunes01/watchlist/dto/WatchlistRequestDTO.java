package io.github.dnunes01.watchlist.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record WatchlistRequestDTO(
        @NotBlank(message = "is required")
        @Size(min = 3, max = 30, message = "must be between 3 and 30 characters")
        String name,

        @Size(max = 100, message = "must be less than 100 characters")
        String description
) {

    public WatchlistRequestDTO {
        name = (name == null) ? null : name.trim();
        description = (description == null) ? null : description.trim();

    }
}
