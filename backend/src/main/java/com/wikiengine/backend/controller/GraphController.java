package com.wikiengine.backend.controller;

import com.wikiengine.backend.dto.GraphStatsDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("/api/graph")
public class GraphController {
    @GetMapping ("/stats")
    public GraphStatsDTO getStats (){
        return new GraphStatsDTO(420 , 3598 , 1);
    }
}
