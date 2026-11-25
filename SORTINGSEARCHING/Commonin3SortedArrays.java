/*
approach: Three pointers

Simple steps
1. Take three pointers: i, j, and k.
2. Compare the current elements of all three arrays.
3. If all three are equal, add the element to the result and move all pointers.
4. Otherwise, move the pointer having the smallest value.
5. Stop when any one array reaches its end.
Complexity
- Time Complexity: O(n1 + n2 + n3)
- Space Complexity: O(m) for the result list, where m is the number of common elements.
*/


import java.util.*;

class Main {
    public static void main(String[] args) {

        int[] a = {1, 5, 10, 20, 30};
        int[] b = {5, 13, 15, 20};
        int[] c = {5, 20};

        int i = 0, j = 0, k = 0;

        List<Integer> result = new ArrayList<>();

        while (i < a.length && j < b.length && k < c.length) {

            if (a[i] == b[j] && b[j] == c[k]) {

                result.add(a[i]);

                i++;
                j++;
                k++;
            }
            else if (a[i] <= b[j] && a[i] <= c[k]) {
                i++;
            }
            else if (b[j] <= a[i] && b[j] <= c[k]) {
                j++;
            }
            else {
                k++;
            }
        }

        System.out.println(result);
    }
}
