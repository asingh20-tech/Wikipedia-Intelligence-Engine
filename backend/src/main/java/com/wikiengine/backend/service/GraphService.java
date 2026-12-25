package com.wikiengine.backend.service;

import com.wikiengine.backend.data.GraphDataLoader;
import com.wikiengine.backend.dto.GraphStatsDTO;
import com.wikiengine.backend.dto.ShortestPathDTO;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import assignment3.Graph;
import assignment3.ShortestPathResult;

@Service
public class GraphService {
    private final GraphDataLoader graphDataLoader;

    public GraphService(GraphDataLoader gl){
        graphDataLoader = gl;
    }

    private GraphStatsDTO stats;
    private Graph graph;

    @PostConstruct
    public void initialize(){
         graph = graphDataLoader.getGraph();
         stats = new GraphStatsDTO(graph.getArticleCount(), graph.getEdgesCount(), graph.countDisjointSets());
    }

    public GraphStatsDTO getStats(){
        return stats;
    }

    public ShortestPathDTO getShortestPath(
            String source, String destination) {

        ShortestPathResult result =
                graph.findShortestPath(source, destination);

        return new ShortestPathDTO(source, destination, result.path(), result.distance(), result.reachable());
    }
}
