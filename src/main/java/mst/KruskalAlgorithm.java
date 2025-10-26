package mst;

import java.util.*;

/**
 * Implementation of Kruskal's algorithm for finding MST
 */
public class KruskalAlgorithm {

    public static MSTResult findMST(Graph graph) {
        long startTime = System.nanoTime();
        long operations = 0;

        List<Edge> mstEdges = new ArrayList<>();
        int totalCost = 0;

        // Create disjoint set
        DisjointSet ds = new DisjointSet();

        // Initialize disjoint set with all nodes
        for (String node : graph.getNodes()) {
            ds.makeSet(node);
        }
        operations += ds.getOperations();

        // Sort edges by weight
        List<Edge> sortedEdges = new ArrayList<>(graph.getEdges());
        Collections.sort(sortedEdges);
        operations += sortedEdges.size() * Math.log(sortedEdges.size()); // sorting complexity

        // Process edges in sorted order
        for (Edge edge : sortedEdges) {
            operations++; // iteration

            String node1 = edge.getFrom();
            String node2 = edge.getTo();

            // Check if adding this edge creates a cycle
            String root1 = ds.find(node1);
            String root2 = ds.find(node2);

            operations++; // comparison
            if (!root1.equals(root2)) {
                // Add edge to MST
                mstEdges.add(edge);
                totalCost += edge.getWeight();
                ds.union(node1, node2);

                // Stop if MST is complete
                if (mstEdges.size() == graph.getNodes().size() - 1) {
                    break;
                }
            }
        }

        operations += ds.getOperations();

        long endTime = System.nanoTime();
        double executionTimeMs = (endTime - startTime) / 1_000_000.0;

        return new MSTResult(mstEdges, totalCost, operations, executionTimeMs);
    }
}