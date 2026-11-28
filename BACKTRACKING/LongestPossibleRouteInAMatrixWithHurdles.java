/*
Approach: DFS + Backtracking.

Time Complexity: \(O(4^{R \times C})\) upper bound.
Space Complexity: \(O(R \times C)\) for visited array and recursion stack.

Step	Code	Purpose
1	row == xd && col == yd	Destination reached
2	Invalid condition	Check boundaries, hurdles and visited cells
3	visited[row][col] = true	Mark current cell
4	Four DFS calls	Explore all directions
5	Math.max()	Find longest path
6	visited[row][col] = false	Backtracking
7	return max + 1	Count current move

*/


class Main {

    static int dfs(int[][] mat, int row, int col,
                   int xd, int yd, boolean[][] visited) {

        // Base condition: destination reached
        if (row == xd && col == yd) {
            return 0;
        }

        // Check invalid positions
        if (row < 0 || col < 0 ||
            row >= mat.length || col >= mat[0].length ||
            mat[row][col] == 0 || visited[row][col]) {
            return -1;
        }

        // Mark current cell as visited
        visited[row][col] = true;

        // Explore all four directions
        int up = dfs(mat, row - 1, col, xd, yd, visited);
        int down = dfs(mat, row + 1, col, xd, yd, visited);
        int left = dfs(mat, row, col - 1, xd, yd, visited);
        int right = dfs(mat, row, col + 1, xd, yd, visited);

        // Find maximum valid path
        int max = Math.max(
            Math.max(up, down),
            Math.max(left, right)
        );

        // Backtrack: unmark current cell
        visited[row][col] = false;

        // If no valid path exists
        if (max == -1) {
            return -1;
        }

        return max + 1;
    }

    public static void main(String[] args) {

        int[][] mat = {
            {1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
            {1, 1, 0, 1, 1, 0, 1, 1, 0, 1},
            {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}
        };

        int xs = 0, ys = 0;
        int xd = 1, yd = 7;

        boolean[][] visited =
            new boolean[mat.length][mat[0].length];

        int result = dfs(mat, xs, ys, xd, yd, visited);

        System.out.println(result);
    }
}
