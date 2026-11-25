/*
TC: O(n × m)
SC: O(1)
Steps
1. Start from the first column.
2. Move diagonally up + right.
3. Row decreases (r--) and column increases (c++).
4. Take all elements from the first column and then elements from the last row, excluding the first-column element because it is already included.
*/

class Main {
    public static void main(String[] args) {

        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int rows = arr.length;
        int cols = arr[0].length;

        // Start diagonals from first column
        for (int i = 0; i < rows; i++) {

            int r = i;
            int c = 0;

            while (r >= 0 && c < cols) {
                System.out.print(arr[r][c] + " ");
                r--;
                c++;
            }
        }

        // Start remaining diagonals from last row
        for (int j = 1; j < cols; j++) {

            int r = rows - 1;
            int c = j;

            while (r >= 0 && c < cols) {
                System.out.print(arr[r][c] + " ");
                r--;
                c++;
            }
        }
    }
}
