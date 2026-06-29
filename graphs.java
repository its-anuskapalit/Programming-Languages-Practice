//public class graphs {
//    int adjmatrix[][];
//    graphs(int node){
//        adjmatrix=new int[node][node]; //4*4[0..]
//    }
//    public void addEdge(int edges[][],boolean isDirected){
//        for(int edge[]: edges){
//            int u=edge[0];
//            int v=edge[1];
//            if(isDirected){
//                //directed
//                adjmatrix[u][v] =1;
//            }
//            else{
//            //undirected
//            adjmatrix[u][v] =1;
//            adjmatrix[v][u] =1;
//        }}
//
//    }
//    public static void main(String args[]){
//    int edges[][]={{0,2},{0,1},{1,3}};
//    int node=4
//    graphs g=new graphs(node);
//    }
//}
//

import java.util.*;
class graphs {
    private int vertices;
    private LinkedList<Integer>[] adjList;

    graphs(int v) {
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
        for (int i = 0; i < vertices; i++) {
            System.out.print("Vertex " + i + ": ");
            for (Integer node : adjList[i])
                System.out.print("-> " + node);
            System.out.println();
        }
    }
}


