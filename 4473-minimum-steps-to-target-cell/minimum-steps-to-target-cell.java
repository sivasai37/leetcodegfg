
class Solution {
    public int minStepsToTarget(int[][] grid, int[] target) {

        int m = grid.length;
        int n = grid[0].length;

        // Up, Right, Down, Left
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        // Direction bit values
        int[] bits = {1, 2, 4, 8};

        boolean[][] visited = new boolean[m][n];

        Queue<int[]> q = new LinkedList<>();

        // Find all valid entrance cells
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {

                boolean entrance =
                    (r == 0 && (grid[r][c] & 1) != 0) ||
                    (c == n - 1 && (grid[r][c] & 2) != 0) ||
                    (r == m - 1 && (grid[r][c] & 4) != 0) ||
                    (c == 0 && (grid[r][c] & 8) != 0);

                if (entrance) {
                    q.offer(new int[]{r, c, 1});
                    visited[r][c] = true;
                }
            }
        }

        // Multi-source BFS
        while (!q.isEmpty()) {

            int[] curr = q.poll();

            int r = curr[0];
            int c = curr[1];
            int steps = curr[2];

            // Check whether target is reached
            if (r == target[0] && c == target[1]) {
                return steps;
            }

            // Explore four directions
            for (int d = 0; d < 4; d++) {

                int nr = r + dr[d];
                int nc = c + dc[d];

                if (nr >= 0 && nr < m &&
                    nc >= 0 && nc < n &&
                    !visited[nr][nc] &&
                    (grid[r][c] & bits[d]) != 0) {

                    visited[nr][nc] = true;

                    q.offer(new int[]{nr, nc, steps + 1});
                }
            }
        }

        return -1;
    }
}
