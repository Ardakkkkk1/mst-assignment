package mst;

import java.util.HashMap;
import java.util.Map;

/**
 * Disjoint Set (Union-Find) data structure for Kruskal's algorithm
 */
public class DisjointSet {
    private Map<String, String> parent;
    private Map<String, Integer> rank;
    private long operations;

    public DisjointSet() {
        this.parent = new HashMap<>();
        this.rank = new HashMap<>();
        this.operations = 0;
    }

    public void makeSet(String node) {
        parent.put(node, node);
        rank.put(node, 0);
        operations++; // counting initialization
    }

    public String find(String node) {
        operations++; // counting find operation
        if (!parent.get(node).equals(node)) {
            parent.put(node, find(parent.get(node))); // path compression
        }
        return parent.get(node);
    }

    public boolean union(String node1, String node2) {
        operations++; // counting union operation
        String root1 = find(node1);
        String root2 = find(node2);

        if (root1.equals(root2)) {
            return false; // already in same set
        }

        // union by rank
        int rank1 = rank.get(root1);
        int rank2 = rank.get(root2);

        if (rank1 > rank2) {
            parent.put(root2, root1);
        } else if (rank1 < rank2) {
            parent.put(root1, root2);
        } else {
            parent.put(root2, root1);
            rank.put(root1, rank1 + 1);
        }
        return true;
    }

    public long getOperations() {
        return operations;
    }
}