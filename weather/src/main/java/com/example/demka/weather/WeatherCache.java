package com.example.demka.weather;

import com.example.demka.weather.model.Root;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Component
public class WeatherCache {

    private static class CacheEntry {
        private final Root data;
        private final long timestamp;

        CacheEntry(Root data) {
            this.data = data;
            this.timestamp = Instant.now().getEpochSecond();
        }
    }

    private final Map<String, CacheEntry> cache = new HashMap<>();
    private static final long TTL = 60; // 1 минута

    public Root get(String key) {
        CacheEntry entry = cache.get(key);
        if (entry == null) return null;

        long now = Instant.now().getEpochSecond();
        if (now - entry.timestamp > TTL) {
            cache.remove(key);
            return null;
        }
        return entry.data;
    }

    public void put(String key, Root data) {
        cache.put(key, new CacheEntry(data));
    }
}