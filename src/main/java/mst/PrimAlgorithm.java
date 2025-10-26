package mst;

import java.util.*;

/**
 * Implementation of Prim's algorithm for finding MST
 */
public class PrimAlgorithm {

    public static MSTResult findMST(Graph graph) {
        long startTime = System.nanoTime();
        long operations = 0;

        Set<String> nodes = graph.getNodes();
        if (nodes.isEmpty()) {
            return new MSTResult(new ArrayList<>(), 0, operations, 0);
        }

        List<Edge> mstEdges = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        PriorityQueue<Edge> pq = new PriorityQueue<>();

        int totalCost = 0;

        // Start from arbitrary node
        String startNode = nodes.iterator().next();
        visited.add(startNode);
        operations++; // adding first node

        // Add all edges from start node to priority queue
        for (Edge edge : graph.getAdjacencyList().get(startNode)) {
            pq.offer(edge);
            operations++; // heap insertion
        }

        // Main loop
        while (!pq.isEmpty() && visited.size() < nodes.size()) {
            Edge currentEdge = pq.poll();
            operations++; // heap extraction

            String nextNode = currentEdge.getTo();

            // Skip if already visited
            if (visited.contains(nextNode)) {
                operations++; // comparison
                continue;
            }

            // Add edge to MST
            mstEdges.add(currentEdge);
            totalCost += currentEdge.getWeight();
            visited.add(nextNode);
            operations++; // adding node to visited

            // Add all edges from newly visited node
            for (Edge edge : graph.getAdjacencyList().get(nextNode)) {
                operations++; // iteration and comparison
                if (!visited.contains(edge.getTo())) {
                    pq.offer(edge);
                    operations++; // heap insertion
                }
            }
        }

        long endTime = System.nanoTime();
        double executionTimeMs = (endTime - startTime) / 1_000_000.0;

        return new MSTResult(mstEdges, totalCost, operations, executionTimeMs);
    }
}