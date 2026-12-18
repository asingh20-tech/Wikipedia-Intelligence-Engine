package com.wikiengine.backend.data;

import assignment3.Graph;
import assignment3.Storage;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Path;

@Component
public class GraphDataLoader {
    private Graph graph ;

    @Value("${wikiengine.data.graph-path}")
    private String datasetPath;

    @PostConstruct
    public void initialize(){
        Path path = Path.of(datasetPath);
        try{
            graph = Storage.readGraph(path);
        } catch (IOException | ClassNotFoundException e) {

            throw new IllegalStateException(
                    "Failed to load graph from: " + path, e);
        }
        if(graph == null){
            throw new IllegalStateException("Graph is null if you want . Dataset path: " + path);
        }
        System.out.println("Edges :"+graph.getEdgesCount());
        System.out.println("Articles :" + graph.getArticleCount());
        System.out.println("Disjoint sets :"+ graph.countDisjointSets());
    }

    public Graph getGraph(){
        return graph;
    }

}
