package com.wikiengine.backend.dto;

import java.util.List;

public record ShortestPathDTO(
        String source,
        String destination,
        List<String> path,
        Double totalDistance,
        boolean reachable
) {
    public ShortestPathDTO {
        path = List.copyOf(path);
    }
}