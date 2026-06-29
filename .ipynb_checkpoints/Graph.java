//import java.util.*;
//
//class Graph {
//    private int vertices;
//    private LinkedList<Integer>[] adjList;
//
//    Graph(int v) {
//        vertices = v;
//        adjList = new LinkedList[v];
//        for (int i = 0; i < v; ++i)
//            adjList[i] = new LinkedList<>();
//    }
//
//    void addEdge(int src, int dest) {
//        adjList[src].add(dest);
//        // For undirected: adjList[dest].add(src);
//    }
//
//    void printGraph() {
//        for (int i = 0; i < vertices; i++) {
//            System.out.print("Vertex " + i + ": ");
//            for (Integer node : adjList[i])
//                System.out.print("-> " + node);
//            System.out.println();
//        }
//    }
//
//}
//class Main {
//    public static void main(String[] args) {
//        Graph g = new Graph(5);
//        g.addEdge(0, 1);
//        g.addEdge(0, 4);
//        g.addEdge(1, 2);
//        g.addEdge(1, 3);
//        g.addEdge(1, 4);
//        g.addEdge(2, 3);
//        g.addEdge(3, 4);
//
//        g.printGraph();
//    }
//}
//
////adjList = [
////        [1, 4],       // Node 0 connects to 1 and 4
////        [2, 3, 4],    // Node 1 connects to 2, 3, and 4
////        [3],          // Node 2 connects to 3
////        [4],          // Node 3 connects to 4
////        []            // Node 4 has no outgoing connections
////        ];

//import java.util.ArrayList;
//
////TRASVERSAL (DFS)
//import java.util.*;
//class Solution {
//
//    public static void dfs(int node, boolean vis[], ArrayList<ArrayList<Integer>> adj,
//                           ArrayList<Integer> ls) {
//
//        //marking current node as visited
//        vis[node] = true;
//        ls.add(node);
//
//        //getting neighbour nodes
//        for(Integer it: adj.get(node)) {
//            if(vis[it] == false) {
//                dfs(it, vis, adj, ls);
//            }
//        }
//    }
//    // Function to return a list containing the DFS traversal of the graph.
//    public ArrayList<Integer> dfsOfGraph(int V, ArrayList<ArrayList<Integer>> adj) {
//        //boolean array to keep track of visited vertices
//        boolean vis[] = new boolean[V+1];
//        vis[0] = true;
//        ArrayList<Integer> ls = new ArrayList<>();
//        dfs(0, vis, adj, ls);
//        return ls;
//    }
//
//    public static void main(String args[]) {
//
//        ArrayList < ArrayList < Integer >> adj = new ArrayList < > ();
//        for (int i = 0; i < 5; i++) {
//            adj.add(new ArrayList < > ());
//        }
//        adj.get(0).add(2);
//        adj.get(2).add(0);
//        adj.get(0).add(1);
//        adj.get(1).add(0);
//        adj.get(0).add(3);
//        adj.get(3).add(0);
//        adj.get(2).add(4);
//        adj.get(4).add(2);
//
//        Solution sl = new Solution();
//        ArrayList < Integer > ans = sl.dfsOfGraph(5, adj);
//        int n = ans.size();
//        for(int i = 0;i<n;i++) {
//            System.out.print(ans.get(i)+" ");
//        }
//    }
//}

//import java.util.*;
//class Graph {
//    private int vertices;
//    private LinkedList<Integer>[] adjList;
//
//    // Constructor to initialize the graph
//    Graph(int v) {
//        vertices = v;
//        adjList = new LinkedList[v];
//        for (int i = 0; i < v; ++i)
//            adjList[i] = new LinkedList<>();
//    }
//
//    // Add an edge to the graph
//    void addEdge(int src, int dest) {
//        adjList[src].add(dest);
//        // For undirected graph: adjList[dest].add(src);
//    }
//
//    // Print the adjacency list representation of the graph
//    void printGraph() {
//        System.out.println("Adjacency List:");
//        for (int i = 0; i < vertices; i++) {
//            System.out.print("Vertex " + i + ": ");
//            for (Integer node : adjList[i])
//                System.out.print("-> " + node);
//            System.out.println();
//        }
//    }
//
//    // DFS helper method
//    private void DFSUtil(int v, boolean[] visited) {
//        visited[v] = true;
//        System.out.print(v + " ");
//
//        for (int n : adjList[v]) {
//            if (!visited[n])
//                DFSUtil(n, visited);
//        }
//    }
//    // DFS traversal
//    void DFS(int startVertex) {
//        System.out.println("DFS traversal starting from vertex " + startVertex + ":");
//        boolean[] visited = new boolean[vertices];
//        DFSUtil(startVertex, visited);
//        System.out.println();
//    }
//    // BFS traversal
//    void BFS(int startVertex) {
//        System.out.println("BFS traversal starting from vertex " + startVertex + ":");
//        boolean[] visited = new boolean[vertices];
//        Queue<Integer> queue = new LinkedList<>();
//
//        visited[startVertex] = true;
//        queue.add(startVertex);
//
//        while (!queue.isEmpty()) {
//            int v = queue.poll();
//            System.out.print(v + " ");
//
//            for (int n : adjList[v]) {
//                if (!visited[n]) {
//                    visited[n] = true;
//                    queue.add(n);
//                }
//            }
//        }
//        System.out.println();
//    }
//}
//class Main {
//    public static void main(String[] args) {
//        Graph g = new Graph(5); // Graph with 5 vertices: 0, 1, 2, 3, 4
//        // Add edges
//        g.addEdge(0, 1);
//        g.addEdge(0, 4);
//        g.addEdge(1, 2);
//        g.addEdge(1, 3);
//        g.addEdge(1, 4);
//        g.addEdge(2, 3);
//        g.addEdge(3, 4);
//        // Print the graph
//        g.printGraph();
//        // Perform DFS and BFS
//        g.DFS(0); // Start DFS from vertex 0
//        g.BFS(0); // Start BFS from vertex 0
//    }
//}

import java.util.*;

class Graph {
    private int vertices;
    private LinkedList<Integer>[] adjList;

    Graph(int v) {
        vertices = v;
        adjList = new LinkedList[v];
        for (int i = 0; i < v; ++i)
            adjList[i] = new LinkedList<>();
    }

    void addEdge(int src, int dest) {
        adjList[src].add(dest);
        // For undirected: adjList[dest].add(src);
    }

    void printGraph() {
        System.out.println("Adjacency List:");
        for (int i = 0; i < vertices; i++) {
            System.out.print("Vertex " + i + ": ");
            for (Integer node : adjList[i])
                System.out.print("-> " + node);
            System.out.println();
        }
    }

    // DFS using Stack (Iterative)
    void DFS_Using_Stack(int startVertex) {
        System.out.println("DFS (using Stack) starting from vertex " + startVertex + ":");
        boolean[] visited = new boolean[vertices];
        Stack<Integer> stack = new Stack<>();

        stack.push(startVertex);

        while (!stack.isEmpty()) {
            int v = stack.pop();

            if (!visited[v]) {
                System.out.print(v + " ");
                visited[v] = true;
            }

            // Push unvisited neighbors (reverse order for consistent output)
            ListIterator<Integer> it = adjList[v].listIterator(adjList[v].size());
            while (it.hasPrevious()) {
                int n = it.previous();
                if (!visited[n]) {
                    stack.push(n);
                }
            }
        }
        System.out.println();
    }

    // BFS using Queue
    void BFS_Using_Queue(int startVertex) {
        System.out.println("BFS (using Queue) starting from vertex " + startVertex + ":");
        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new LinkedList<>();

        visited[startVertex] = true;
        queue.add(startVertex);

        while (!queue.isEmpty()) {
            int v = queue.poll();
            System.out.print(v + " ");

            for (int n : adjList[v]) {
                if (!visited[n]) {
                    visited[n] = true;
                    queue.add(n);
                }
            }
        }
        System.out.println();
    }
}

class Main {
    public static void main(String[] args) {
        Graph g = new Graph(5);

        g.addEdge(0, 1);
        g.addEdge(0, 4);
        g.addEdge(1, 2);
        g.addEdge(1, 3);
        g.addEdge(1, 4);
        g.addEdge(2, 3);
        g.addEdge(3, 4);

        g.printGraph();

        g.DFS_Using_Stack(0); // DFS with stack
        g.BFS_Using_Queue(0); // BFS with queue
    }
}
