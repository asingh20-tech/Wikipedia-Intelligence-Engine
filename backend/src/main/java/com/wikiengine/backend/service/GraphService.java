package com.wikiengine.backend.service;

import com.wikiengine.backend.data.GraphDataLoader;
import com.wikiengine.backend.dto.GraphStatsDTO;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import assignment3.Graph;

@Service
public class GraphService {
    private final GraphDataLoader graphDataLoader;

    public GraphService(GraphDataLoader gl){
        graphDataLoader = gl;
    }

    private GraphStatsDTO stats;
    Graph graph;

    @PostConstruct
    public void Initialize(){
         graph = graphDataLoader.getGraph();
    }

    public GraphStatsDTO getStats(){
        return new GraphStatsDTO(graph.getArticleCount() , graph.getEdgesCount(), graph.countDisjointSets());
    }
}
