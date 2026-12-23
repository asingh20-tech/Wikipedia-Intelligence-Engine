package assignment3;

import java.util.List;

public record ShortestPathResult (List<String> path , Double distance , boolean reachable){
    public ShortestPathResult{
        path = List.copyOf(path);
    }
}
