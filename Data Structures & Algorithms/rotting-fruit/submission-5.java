class Solution {
    /*
    2

    count how many fresh fruits, if there is still remainning fresh fruits, return -1
    Edge case:
    1. remainning fresh fruits
    2.

    */
    public int orangesRotting(int[][] grid) {
        int count = 0;
        int minutes = 0;
        Queue<int[]> q = new LinkedList<>();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    count++;
                }
                if (grid[i][j] == 2) {
                    q.offer(new int[] {i, j});
                }
            }
        }

        while (!q.isEmpty() && count > 0) {
            int size = q.size();
            for (int a = 0; a < size; a++) {
                int[] pos = q.poll();
                int[][] dir = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
                for (int i = 0; i < 4; i++) {
                    int next_row = pos[0] + dir[i][0];
                    int next_col = pos[1] + dir[i][1];
                    if (next_row < 0 || next_row >= grid.length || next_col < 0
                        || next_col >= grid[0].length || grid[next_row][next_col] != 1) {
                        continue;
                    }

                    grid[next_row][next_col] = 2;
                    count--;
                    q.offer(new int[] {next_row, next_col});
                }
                
            }
            minutes++;
        }
        if (count == 0) {
            return minutes;
        }
        return -1;
    }
}
