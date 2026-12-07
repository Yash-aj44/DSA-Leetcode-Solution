class Solution {
    private void dfs(int i, List<List<Integer>> adjList, boolean[] vis) {
        vis[i] = true;

        for (int it : adjList.get(i)) {
            if (!vis[it])
                dfs(it, adjList, vis);
        }
    }

    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;

        List<List<Integer>> adjList = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
        }

        // Build the adjacency list
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (isConnected[i][j] == 1) {
                    adjList.get(i).add(j);
                    adjList.get(j).add(i);
                }
            }
        }

        boolean[] vis = new boolean[n];
        int cnt = 0;

        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                cnt++;
                dfs(i, adjList, vis);
            }
        }

        return cnt;
    }
}