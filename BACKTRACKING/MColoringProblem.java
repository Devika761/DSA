/*
STEPS

Create a color array of size V, initially filled with 0 (uncolored).
Start coloring from vertex 0.
Try each color from 1 to m.
Use isSafe() to check whether any adjacent vertex already has the same color.
If safe, assign the color to the current vertex.
Recursively move to the next vertex.
If no color works, backtrack by resetting the current vertex's color to 0.
If all vertices are colored successfully, return true.
If all possibilities fail, return false.
-----------

Part	Purpose
isSafe()	Checks whether a color can be assigned
solve()	Recursively colors vertices
color[vertex] = c	Assigns a color
solve(vertex + 1, ...)	Moves to the next vertex
color[vertex] = 0	Backtracks
vertex == V	All vertices colored successfully


Time Complexity: \(O(V \times m^V + E)\)
Auxiliary Space: \(O(V)\) for the color array and recursion stack, excluding the adjacency list.
*/

import java.util.*;

class Main {

    static boolean isSafe(int vertex, int c, int[] color,
                          ArrayList<ArrayList<Integer>> adj) {

        for (int neighbour : adj.get(vertex)) {
            if (color[neighbour] == c) {
                return false;
            }
        }

        return true;
    }

    static boolean solve(int vertex, int[] color,
                         ArrayList<ArrayList<Integer>> adj,
                         int m, int V) {

        if (vertex == V) {
            return true;
        }

        for (int c = 1; c <= m; c++) {

            if (isSafe(vertex, c, color, adj)) {

                color[vertex] = c;

                if (solve(vertex + 1, color, adj, m, V)) {
                    return true;
                }

                color[vertex] = 0;
            }
        }

        return false;
    }

    static boolean graphColoring(int V, int[][] edges, int m) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] color = new int[V];

        return solve(0, color, adj, m, V);
    }

    public static void main(String[] args) {

        int V = 3;
        int m = 2;

        int[][] edges = {
            {0, 1},
            {0, 2},
            {1, 2}
        };

        System.out.println(graphColoring(V, edges, m));
    }
}