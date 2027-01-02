package io.github.dnunes01.watchlist.service;

import io.github.dnunes01.watchlist.dto.WatchlistRequestDTO;
import io.github.dnunes01.watchlist.dto.WatchlistResponseDTO;
import io.github.dnunes01.watchlist.exception.DuplicateEntryException;
import io.github.dnunes01.watchlist.exception.NotFoundWatchlistException;
import io.github.dnunes01.watchlist.model.Watchlist;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class WatchlistService {
    private final Map<Long, Watchlist> watchlists = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public WatchlistResponseDTO create(WatchlistRequestDTO watchlistRequestDTO) {
        for (Watchlist watchlist : watchlists.values()) {
            if (watchlist.name().equalsIgnoreCase(watchlistRequestDTO.name())) {
                throw new DuplicateEntryException("Watchlist " + watchlist.name() + " already exists");
            }
        }
        Long id = nextId.getAndIncrement();
        Watchlist watchlist = new Watchlist(id, watchlistRequestDTO.name(), watchlistRequestDTO.description());
        watchlists.put(id, watchlist);
        return new WatchlistResponseDTO(id, watchlistRequestDTO.name(), watchlistRequestDTO.description());
    }

    public List<WatchlistResponseDTO> getAll() {
        return watchlists.values().stream()
                .sorted(Comparator.comparingLong(Watchlist::id))
                .map(w -> new WatchlistResponseDTO(w.id(), w.name(), w.description()))
                .toList();
    }

    public WatchlistResponseDTO get(Long id) {
        Watchlist watchlist = watchlists.get(id);
        if (watchlist == null) {
            throw new NotFoundWatchlistException("Watchlist: " + id + " not found");
        }
        return new WatchlistResponseDTO(watchlist.id(), watchlist.name(), watchlist.description());
    }

    public void delete(Long id) {
        if (watchlists.remove(id) == null) {
            throw new NotFoundWatchlistException("Watchlist: " + id + " not found");
        }
    }

    public WatchlistResponseDTO update(Long id, WatchlistRequestDTO watchlistRequestDTO) {
        Watchlist watchlist = watchlists.get(id);
        if (watchlist == null) {
            throw new NotFoundWatchlistException("Watchlist: " + id + " not found");
        }
        for (Watchlist w : watchlists.values()) {
            if (w.name().equalsIgnoreCase(watchlistRequestDTO.name())
                    && !w.id().equals(watchlist.id())) {
                throw new DuplicateEntryException("Watchlist " + w.name() + " already exists");
            }
        }
        Watchlist updated = new Watchlist(id, watchlistRequestDTO.name(), watchlistRequestDTO.description());
        watchlists.replace(id, updated);
        return new WatchlistResponseDTO(updated.id(), updated.name(), updated.description());
    }
}
