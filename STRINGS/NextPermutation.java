/*
Find the pivot.
Find the next greater element and swap.
Reverse the remaining elements.

*/


import java.util.Arrays;

class Main {
    public static void main(String[] args) {

        int arr[] = {1, 3, 5, 4, 2};

        int n = arr.length;

        // Step 1: Find pivot
        int i = n - 2;

        while (i >= 0 && arr[i] >= arr[i + 1]) {
            i--;
        }

        // Step 2: Find the smallest greater element and swap
        if (i >= 0) {

            int j = n - 1;

            while (arr[j] <= arr[i]) {
                j--;
            }

            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }

        // Step 3: Reverse the elements after pivot
        int start = i + 1;
        int end = n - 1;

        while (start < end) {

            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }

        System.out.println(Arrays.toString(arr));
    }
}


Complexity
- Time Complexity: O(n)
- Space Complexity: O(1)