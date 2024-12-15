package org.poo;

import org.jgrapht.Graph;
import org.jgrapht.GraphPath;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;
import org.jgrapht.alg.shortestpath.DijkstraShortestPath;

public final class ExchangeRateGraph {
    private final Graph<String, DefaultWeightedEdge> graph;

    public ExchangeRateGraph() {
        this.graph = new SimpleDirectedWeightedGraph<>(DefaultWeightedEdge.class);
    }

    /**
     *
     * @param from
     * @param to
     * @param rate
     */
    public void addExchangeRate(final String from, final String to, final double rate) {
        graph.addVertex(from);
        graph.addVertex(to);

        if (!graph.containsEdge(from, to)) {
            graph.setEdgeWeight(graph.addEdge(from, to), rate);
        }

        if (!graph.containsEdge(to, from)) {
            graph.setEdgeWeight(graph.addEdge(to, from), 1 / rate);
        }
    }

    /**
     *
     * @param from
     * @param to
     * @return
     */
    public Double getExchangeRate(final String from, final String to) {
        if (!graph.containsVertex(from) || !graph.containsVertex(to)) {
            return null;
        }
        DijkstraShortestPath<String, DefaultWeightedEdge> dijkstra =
                new DijkstraShortestPath<>(graph);
        GraphPath<String, DefaultWeightedEdge> path = dijkstra.getPath(from, to);

        double rate = 1;
        for (DefaultWeightedEdge edge : path.getEdgeList()) {
            rate *= graph.getEdgeWeight(edge);
        }
        return rate == Double.POSITIVE_INFINITY ? null : rate;
    }
}
