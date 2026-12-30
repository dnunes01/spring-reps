package io.github.dnunes01.watchlist.controller;

import io.github.dnunes01.watchlist.dto.WatchlistRequestDTO;
import io.github.dnunes01.watchlist.dto.WatchlistResponseDTO;
import io.github.dnunes01.watchlist.service.WatchlistService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/watchlists")
public class WatchlistController {

    private final WatchlistService watchlistService;

    public WatchlistController(WatchlistService watchlistService) {
        this.watchlistService = watchlistService;
    }

    @PostMapping
    public ResponseEntity<WatchlistResponseDTO> create(@Valid @RequestBody WatchlistRequestDTO watchlistRequestDTO) {
        WatchlistResponseDTO responseDTO = watchlistService.create(watchlistRequestDTO);
        URI uri = URI.create("/api/v1/watchlists/" + responseDTO.id());
        return ResponseEntity.created(uri).body(responseDTO);
    }

}
