package com.wikiengine.backend.service;

import com.wikiengine.backend.dto.GraphStatsDTO;
import org.springframework.stereotype.Service;
import assignment3.Graph;

@Service
public class GraphService {

    public GraphStatsDTO getStats(){
        return new GraphStatsDTO(420 , 3598 , 1);
    }
}
