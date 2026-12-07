
class Solution {

    public boolean validPath(int n, int[][] edges, int source, int destination) {

        // Step 1: Create adjacency list
        ArrayList<ArrayList<Integer>> adj_list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj_list.add(new ArrayList<>());
        }

        // Step 2: Add edges (undirected graph)
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj_list.get(u).add(v);
            adj_list.get(v).add(u);
        }

        // Step 3: Visited array
        boolean[] visited = new boolean[n];

        // Step 4: BFS initialization
        Queue<Integer> q = new LinkedList<>();

        q.add(source);
        visited[source] = true;

        // Step 5: BFS traversal
        while (!q.isEmpty()) {

            int curr = q.poll();

            if (curr == destination) {
                return true;
            }

            for (int i : adj_list.get(curr)) {

                if (!visited[i]) {

                    q.add(i);
                    visited[i] = true;
                }
            }
        }

        return false;
    }
}
