class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        int count = 0;
        boolean[] visited = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                count++;
                visited[i] = true;
                q.offer(i);
                while (!q.isEmpty()) {
                    int current = q.poll(); // 0
                    for (int edge : graph.get(current)) {
                        if (!visited[edge]) {
                            visited[edge] = true;
                            q.offer(edge);
                        }
                    }
                }
            }
        }
        return count;
    }
}
