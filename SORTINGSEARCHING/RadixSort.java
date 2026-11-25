/*
Radix Sort
1. Find the largest element.
2. Count its digits to determine the number of passes.
3. Sort by ones digit.
4. Sort by tens digit.
5. Sort by hundreds digit.
6. Continue until all digit positions are processed.
One important concept: We use a stable sorting algorithm (usually Counting Sort) for every pass. This preserves the previous digit ordering.

Time Complexity: O(d × n), where d = number of digits in the largest element.
Space Complexity: O(n) – output array and count array (size 10).
*/

import java.util.*;

class Main {

    static void countingSort(int[] arr, int exp) {

        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        // Count occurrences of each digit
        for (int i = 0; i < n; i++) {
            int digit = (arr[i] / exp) % 10;
            count[digit]++;
        }

        // Calculate cumulative frequency
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        // Place elements in output array
        for (int i = n - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;

            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }

        // Copy output to original array
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }

    static void radixSort(int[] arr) {

        int max = arr[0];

        // Find largest element
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // Sort digit by digit
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSort(arr, exp);
        }
    }

    public static void main(String[] args) {

        int[] arr = {170, 45, 75, 90, 802, 24, 2, 66};

        radixSort(arr);

        System.out.println(Arrays.toString(arr));
    }
}