package com.wikiengine.backend.dto;

public record GraphStatsDTO (
        int articles,
        int edges,
        int disjointSets
)
{}
