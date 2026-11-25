/*
For each rectangle:
1. Fill the top row from left to right.
2. Fill the bottom row from left to right.
3. Fill the left column from top to bottom.
4. Fill the right column from top to bottom.
5. Move all four boundaries inward:
   - top++
   - bottom--
   - left++
   - right--
6. Change the character from X to O, or O to X.
----------------------------------
Time Complexity: O(m × n) — every matrix cell is filled once.



Space Complexity: O(m × n) — for the matrix.
*/


class Main {

    public static void main(String[] args) {

        int m = 6;
        int n = 7;

        char[][] matrix = new char[m][n];

        int top = 0;
        int bottom = m - 1;
        int left = 0;
        int right = n - 1;

        char ch = 'X';

        while (top <= bottom && left <= right) {

            // Fill top row
            for (int j = left; j <= right; j++) {
                matrix[top][j] = ch;
            }

            // Fill bottom row
            for (int j = left; j <= right; j++) {
                matrix[bottom][j] = ch;
            }

            // Fill left column
            for (int i = top; i <= bottom; i++) {
                matrix[i][left] = ch;
            }

            // Fill right column
            for (int i = top; i <= bottom; i++) {
                matrix[i][right] = ch;
            }

            // Move boundaries inward
            top++;
            bottom--;
            left++;
            right--;

            // Change character
            ch = (ch == 'X') ? 'O' : 'X';
        }

        // Print matrix
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
