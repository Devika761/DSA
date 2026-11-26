/*
Approach: Backtracking (DFS + Recursion)
Step	Action
1	Start at (0,0)
2	Check whether the cell is valid
3	Mark it as visited
4	Try Up, Down, Left, Right
5	If destination is reached, store the path
6	Undo the movement and visited status
7	Explore other possible paths

Complexity
- Time Complexity: \(O(4^{N \times M})\) — explores possible paths.
- Space Complexity: \(O(N \times M)\) — visited array and recursion stack in the worst case.
Here, N = rows and M = columns.
*/


import java.util.*;

class Main {

    static ArrayList<String> result = new ArrayList<>();

    static void solve(int[][] maze, int row, int col,
                      boolean[][] visited, String path) {

        // Check invalid positions
        if (row < 0 || col < 0 ||
            row >= maze.length ||
            col >= maze[0].length ||
            maze[row][col] == 0 ||
            visited[row][col]) {
            return;
        }

        // Check destination
        if (row == maze.length - 1 &&
            col == maze[0].length - 1) {
            result.add(path);
            return;
        }

        // Mark current cell as visited
        visited[row][col] = true;

        // Move DOWN
        solve(maze, row + 1, col, visited, path + "D");

        // Move RIGHT
        solve(maze, row, col + 1, visited, path + "R");

        // Move UP
        solve(maze, row - 1, col, visited, path + "U");

        // Move LEFT
        solve(maze, row, col - 1, visited, path + "L");

        // Backtrack: unmark current cell
        visited[row][col] = false;
    }

    public static void main(String[] args) {

        int[][] maze = {
            {1, 0, 0, 0},
            {1, 1, 0, 1},
            {1, 1, 0, 0},
            {0, 1, 1, 1}
        };

        boolean[][] visited =
            new boolean[maze.length][maze[0].length];

        solve(maze, 0, 0, visited, "");

        System.out.println(result);
    }
}
