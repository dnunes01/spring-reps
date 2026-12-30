package io.github.dnunes01.watchlist.service;

import io.github.dnunes01.watchlist.dto.WatchlistRequestDTO;
import io.github.dnunes01.watchlist.dto.WatchlistResponseDTO;
import io.github.dnunes01.watchlist.exception.DuplicateEntryException;
import io.github.dnunes01.watchlist.exception.NotFoundWatchlistException;
import io.github.dnunes01.watchlist.model.Watchlist;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class WatchlistService {
    private final Map<Long, Watchlist> watchlistMap = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public WatchlistResponseDTO create(WatchlistRequestDTO watchlistRequestDTO) {

        for  (Watchlist watchlist : watchlistMap.values()) {
            if (watchlist.name().equalsIgnoreCase(watchlistRequestDTO.name())) {
                throw new DuplicateEntryException("Watchlist " + watchlist.name() + " already exists");
            }
        }

        Long id =  nextId.getAndIncrement();
        Watchlist watchlist = new Watchlist(id, watchlistRequestDTO.name(), watchlistRequestDTO.description());
        watchlistMap.put(id, watchlist);
        return new WatchlistResponseDTO(id, watchlistRequestDTO.name(), watchlistRequestDTO.description());

    }

    public WatchlistResponseDTO get(Long id) {
        if (!watchlistMap.containsKey(id)) {
            throw new NotFoundWatchlistException("Watchlist: " + id + " not found");
        }
        Watchlist watchlist = watchlistMap.get(id);
        return new WatchlistResponseDTO(watchlist.id(), watchlist.name(), watchlist.description());
    }
}
