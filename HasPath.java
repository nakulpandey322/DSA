import java.util.*;
public class HasPath {
        public static boolean hasPath(
                ArrayList<Integer>[] graph,
                int src,
                int dest,
                boolean[] visited
        ) {

            // Base Case
            if (src == dest) {
                return true;
            }

            // Mark current node visited
            visited[src] = true;

            // Visit all neighbours
            for (int neighbour : graph[src]) {

                if (!visited[neighbour]) {

                    if (hasPath(graph, neighbour, dest, visited)) {
                        return true;
                    }
                }
            }

            return false;
        }

        public static void main(String[] args) {

            int V = 6;

            ArrayList<Integer>[] graph = new ArrayList[V];

            for (int i = 0; i < V; i++) {
                graph[i] = new ArrayList<>();
            }

            // Undirected graph
            graph[0].add(1);
            graph[1].add(0);

            graph[0].add(3);
            graph[3].add(0);

            graph[1].add(2);
            graph[2].add(1);

            graph[2].add(3);
            graph[3].add(2);

            graph[3].add(4);
            graph[4].add(3);

            graph[4].add(5);
            graph[5].add(4);

            int src = 0;
            int dest = 5;

            boolean[] visited = new boolean[V];

            System.out.println(
                    hasPath(graph, src, dest, visited)
            );
        }
    }
