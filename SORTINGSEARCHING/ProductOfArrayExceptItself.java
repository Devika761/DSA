/*
Time Complexity: \(O(n)\) – Two loops, each traverses the array once.
Space Complexity: \(O(1)\) auxiliary space – We use only a result array, which is not counted as extra space.

Prefix and Suffix Product (Two Passes)
Create a result array of size n.
Initialize product = 1.
First loop (left to right): Store the left product in res[i], then multiply product by arr[i].
Reset product = 1.
Second loop (right to left): Multiply res[i] by the right product, then multiply product by arr[i].
Return the result array.

*/


import java.util.*;

class Main {

    public static void main(String[] args) {

        int[] arr = {10, 3, 5, 6, 2};

        Solution sol = new Solution();

        int[] result = sol.productExceptSelf(arr);

        System.out.println(Arrays.toString(result));
    }
}

class Solution {

    public int[] productExceptSelf(int[] arr) {

        int n = arr.length;
        int[] res = new int[n];

        // First pass: Left products
        int product = 1;

        for (int i = 0; i < n; i++) {
            res[i] = product;
            product = product * arr[i];
        }

        // Second pass: Right products
        product = 1;

        for (int i = n - 1; i >= 0; i--) {
            res[i] = res[i] * product;
            product = product * arr[i];
        }

        return res;
    }
}
