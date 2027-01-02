package io.github.dnunes01.watchlist.controller;

import io.github.dnunes01.watchlist.dto.WatchlistRequestDTO;
import io.github.dnunes01.watchlist.dto.WatchlistResponseDTO;
import io.github.dnunes01.watchlist.service.WatchlistService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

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

    @GetMapping("/{id}")
    public ResponseEntity<WatchlistResponseDTO> get(@PathVariable Long id) {
        return ResponseEntity.ok().body(watchlistService.get(id));
    }

    @GetMapping
    public ResponseEntity<List<WatchlistResponseDTO>> getAll() {
        return ResponseEntity.ok().body(watchlistService.getAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        watchlistService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<WatchlistResponseDTO> update(@PathVariable Long id, @Valid @RequestBody WatchlistRequestDTO watchlistRequestDTO) {
        return ResponseEntity.ok().body(watchlistService.update(id, watchlistRequestDTO));
    }
}
