/*

Remember all four boundary updates
After printing	Update	Direction
Top row	top++	Down
Right column	right--	Left
Bottom row	bottom--	Up
Left column	left++	Right

----------------------
while (top <= bottom && left <= right)
There are two conditions:
1. top <= bottom — There must be at least one remaining row.
2. left <= right — There must be at least one remaining column.
------------------------------
Time Complexity (TC)
O(m × n)
- m = number of rows.
- n = number of columns.
- Every matrix element is visited exactly once.
Space Complexity (SC)
O(1) auxiliary space
*/


import java.util.*;

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        List<Integer> result = new ArrayList<>();

        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {

            for (int i = left; i <= right; i++) {
                result.add(matrix[top][i]);
            }
            top++;

            for (int i = top; i <= bottom; i++) {
                result.add(matrix[i][right]);
            }
            right--;

            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result.add(matrix[bottom][i]);
                }
                bottom--;
            }

            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result.add(matrix[i][left]);
                }
                left++;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        Solution obj = new Solution();

        System.out.println(obj.spiralOrder(matrix));
    }
}