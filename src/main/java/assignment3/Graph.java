package assignment3;

import assignment3.exception.ArticleNotFoundException;

import java.util.*;

public class Graph implements java.io.Serializable{
    private static final long serialVersionUID = 1L;

    HashMap<String, Node> nodes; //url as key and Node

    public Graph(ArrayList<WikiPedia> pages, HashMap<String, String> redirectUrl , HT documentFrequency){
        nodes = new HashMap<>();

        for (int i = 0 ; i < pages.size() ; i ++){
            Node node  = new Node(pages.get(i));
            nodes.put(pages.get(i).url, node);
        }

        for (Node src : nodes.values()){
            HashSet<Node> connected = new HashSet<>();

           for (String link : src.page.outgoingLinks){
               String url = redirectUrl.getOrDefault(link,link);
               Node dst = nodes.get(url);
               if (dst != null){
                   if (src == dst ){
                       continue;
                   }
                   if (connected.contains(dst)){
                       continue;
                   }
                   double weight = (1-src.page.ht.compare(dst.page.ht , documentFrequency , pages.size()));
                   Edge edge = new Edge(src , dst , weight);
                   src.edges.add(edge);
                   connected.add(dst);
                }
           }
        }
    }

    public int getArticleCount(){
        return nodes.size();
    }

    public int getEdgesCount(){
        int count =0;
        for (Node node : nodes.values()){
            count += node.edges.size();
        }
        return count;
    }




    public int countDisjointSets() {
        for (Node src : nodes.values()) {
            src.initializeDisjointSet();
        }
        for (Node src : nodes.values()) {
            for (Edge edge : src.edges) {
                src.unionDisjointSets(edge.src, edge.dst);
            }
        }
        int count = 0 ;
        for (Node src : nodes.values()){
            if (src.disjointSet == src){
                count ++;
            }
        }
        return count;
    }

    public void buildShortestPathTree(Node root, Node destination) {
        PriorityQueue<QueueEntry> pq = new PriorityQueue<>(Comparator.comparingDouble(i-> i.distance));
        for (Node node : nodes.values()){
            node.best = Double.MAX_VALUE;
            node.parent = null;
        }
        root.best = 0.0;
        QueueEntry r = new QueueEntry(root , 0.0);
        pq.add(r);
        QueueEntry p;
        while ( (p = pq.poll()) != null) {
            if (p.distance > p.node.best){ // already got the best path
                continue;
            }
            if (p.node == destination){
                break;
            }
            for (Edge e : p.node.edges) {
                Node s = e.src, d = e.dst;
                double w = s.best + e.weight; // was: w = e.weight;
                if (w < d.best) { // Is this route cheaper than the old route to d?
                    d.parent = s;
                    d.best = w;
                    QueueEntry dqe = new QueueEntry(d,d.best);
                    pq.add(dqe);

                }
            }
        }
    }

    public ShortestPathResult findShortestPath(Node root , Node destination){
        HashMap<Node, Double> distances = new HashMap<>();
        HashMap<Node, Node> parents = new HashMap<>();
        PriorityQueue<QueueEntry> pq = new PriorityQueue<>(Comparator.comparingDouble(i-> i.distance));
        distances.put(root, 0.0);
        QueueEntry r = new QueueEntry(root, 0.0);
        pq.add(r);
        QueueEntry p;
        while ( (p = pq.poll()) != null) {
            if (p.distance > distances.get(p.node)) {
                continue;
            }
            if (p.node == destination) {
                break;
            }
            for (Edge e : p.node.edges) {
                Node s = e.src, d = e.dst;
                double w = distances.get(s) + e.weight;
                if (w < distances.getOrDefault(d, Double.POSITIVE_INFINITY)) {
                    parents.put(d, s);
                    distances.put(d, w);
                    QueueEntry dqe = new QueueEntry(d, w);
                    pq.add(dqe);
                }
            }

        }
        ArrayList<String> path = new ArrayList<>();
        // Destination is unreachable
        if (!distances.containsKey(destination)) {
            return new ShortestPathResult(List.of(), null, false);
        }

        // Reconstruct the shortest path
        for (Node current = destination;
             current != null;
             current = parents.get(current)) {
            path.add(normalizeTitle(current.page.title));
        }
        Collections.reverse(path);
        return new ShortestPathResult(path, distances.get(destination), true);
    }



    public ArrayList<Node> getShortestPath(Node root , Node destination){
        ArrayList <Node> path = new ArrayList<>();
        buildShortestPathTree(root, destination);
        if (destination.best == Double.MAX_VALUE){
            return path;
        }
        Node current = destination;
        while (current != null) {
            path.add(current);
            current = current.parent;
        }
        Collections.reverse(path);

    return  path;
    }
    private String normalizeTitle(String title) {
        return title.replaceFirst("\\s+Wikipedia$", "").strip();
    }

    private Node findNodeByTitle(String title) {

        if (title == null) {
            return null;
        }

        String normalizedTitle = normalizeTitle(title);

        for (Node node : nodes.values()) {
            String storedTitle = normalizeTitle(node.page.title);
            if (storedTitle.equalsIgnoreCase(normalizedTitle)) {
                return node;
            }
        }

        return null;
    }

    public ShortestPathResult findShortestPath(String source, String destination) {
        Node sorce = findNodeByTitle(source);
        Node destinaantion = findNodeByTitle(destination);

        if (sorce == null) {
            throw new ArticleNotFoundException(
                    "Source article not found: " + source);
        }

        if (destinaantion == null) {
            throw new ArticleNotFoundException(
                    "Destination article not found: " + destination);
        }

        return findShortestPath(sorce, destinaantion);
    }

    private static class QueueEntry {
        final Node node;
        final double distance;

        public QueueEntry(Node node, double distance) {
            this.node = node;
            this.distance = distance;
        }
    }
}
