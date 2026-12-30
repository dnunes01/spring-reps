package io.github.dnunes01.watchlist.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record WatchlistRequestDTO(
        @NotBlank
        @Size(min = 3, max = 30)
        String name,

        @Size(max = 100)
        String description
) {

    public WatchlistRequestDTO {
        name = (name == null) ? null : name.trim();
        description = (description == null) ? null : description.trim();

    }
}
