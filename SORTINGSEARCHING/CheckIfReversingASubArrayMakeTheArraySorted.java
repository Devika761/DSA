/*

Approach name: Find Unsorted Subarray + Reverse + Verify.

Find the first position where arr[i] > arr[i+1].
Find the last position where the ascending order is broken.
Reverse the subarray between those two positions.
Check whether the entire array is sorted.
If sorted, return "Yes"; otherwise, return "No".

Time Complexity: \(O(n)\) – Finding positions, reversing and checking take linear time.
Space Complexity: \(O(1)\) – Reversal is performed in the same array without an extra array.
*/


class Main {

    public static void main(String[] args) {

        int[] arr = {1, 2, 5, 4, 3};

        int n = arr.length;

        int start = -1;
        int end = -1;

        // Find the first unsorted position
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                start = i;
                break;
            }
        }

        // Find the last unsorted position
        for (int i = n - 1; i > 0; i--) {
            if (arr[i] < arr[i - 1]) {
                end = i;
                break;
            }
        }

        // Reverse the subarray
        if (start != -1) {

            while (start < end) {

                int temp = arr[start];
                arr[start] = arr[end];
                arr[end] = temp;

                start++;
                end--;
            }
        }

        // Check whether the array is sorted
        boolean sorted = true;

        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                sorted = false;
                break;
            }
        }

        System.out.println(sorted ? "Yes" : "No");
    }
}
