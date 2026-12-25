package com.wikiengine.backend.controller;

import com.wikiengine.backend.dto.GraphStatsDTO;
import com.wikiengine.backend.dto.ShortestPathDTO;
import com.wikiengine.backend.service.GraphService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("/api/graph")
public class GraphController {
    private final GraphService graphService;

    public GraphController(GraphService graphService) {
        this.graphService = graphService;
    }

    @GetMapping ("/stats")
    public GraphStatsDTO getStats (){
        return graphService.getStats();
    }

    @GetMapping("/path")
    public ShortestPathDTO getShortestPath(@RequestParam("source") String source, @RequestParam("destination") String destination){
        return graphService.getShortestPath(source,destination);
    }
}
