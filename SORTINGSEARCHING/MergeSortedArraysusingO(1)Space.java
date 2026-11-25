/*
Complexity
- Time: O((n + m) log(n + m)) – Sorting the combined array.
- Space: O(n + m) – Creating the third array.
Remember these three important things
1. c[i] = a[i] → Copy first array.
2. c[n + j] = b[j] → Copy second array after the first.
3. Sort c, then divide it according to the original sizes.
*/

import java.util.*;

class Main {
    public static void main(String[] args) {

        int[] a = {2, 4, 7, 10};
        int[] b = {2, 3};

        int n = a.length;
        int m = b.length;

        int[] c = new int[n + m];

        // Copy a into c
        for (int i = 0; i < n; i++) {
            c[i] = a[i];
        }

        // Copy b into c
        for (int j = 0; j < m; j++) {
            c[n + j] = b[j];
        }

        // Sort c
        Arrays.sort(c);

        // Copy first n elements into a
        for (int i = 0; i < n; i++) {
            a[i] = c[i];
        }

        // Copy remaining m elements into b
        for (int j = 0; j < m; j++) {
            b[j] = c[n + j];
        }

        System.out.println("Array a: " + Arrays.toString(a));
        System.out.println("Array b: " + Arrays.toString(b));
    }
}
--------------------------------------------------------------------
/*
This approach we are using because we no need to create any extra space--complete Gap Method!

Steps in simple terms
1. Find the total number of elements in both arrays.
2. Calculate the initial gap using (total + 1) / 2.
3. Set left = 0 and right = left + gap.
4. Compare the values at the left and right indices.
5. If the left value is greater, swap them.
6. Move both pointers one position forward.
7. Continue until right reaches the end of the combined array.
8. Reduce the gap using (gap + 1) / 2.
9. Repeat until gap = 1 comparisons are completed.
10. Stop. Both arrays are sorted.

Complexity	Value	Reason
Time	O((n+m) log(n+m))	Multiple gap rounds
Auxiliary Space	O(1)	No extra array used

Remember:
- right < total checks whether another comparison is possible.
- gap = (gap + 1) / 2 calculates the next gap.
- left++ and right++ move both pointers forward.
--------------------------------------------
Case 1: Both indexes belong to A

left = 0, right = 2

Both values are in array A.

So we swap inside A.

Case 2: Left belongs to A, right belongs to B

left = 1, right = 4

We swap one value in A with one value in B.

Case 3: Both indexes belong to B

left = 4, right = 5

Both values are in array B.

So we swap inside B.
*/

import java.util.*;

class Main {

    public static void main(String[] args) {

        int[] a = {2, 4, 7, 10};
        int[] b = {2, 3};

        int n = a.length;
        int m = b.length;

        int total = n + m;

        // Calculate initial gap
        int gap = (total + 1) / 2;

        while (gap > 0) {

            int left = 0;
            int right = left + gap;

            // Compare elements at gap distance
            while (right < total) {

                int x, y;

                // Get left value
                if (left < n) {
                    x = a[left];
                } else {
                    x = b[left - n];
                }

                // Get right value
                if (right < n) {
                    y = a[right];
                } else {
                    y = b[right - n];
                }

                // Swap if left value is greater
                if (x > y) {

                    if (left < n && right < n) {
                        a[left] = y;
                        a[right] = x;
                    }
                    else if (left < n && right >= n) {
                        a[left] = y;
                        b[right - n] = x;
                    }
                    else {
                        b[left - n] = y;
                        b[right - n] = x;
                    }
                }

                left++;
                right++;
            }

            // Stop after completing gap = 1 round
            if (gap == 1) {
                break;
            }

            // Calculate next gap
            gap = (gap + 1) / 2;
        }

        System.out.println("Array A: " + Arrays.toString(a));
        System.out.println("Array B: " + Arrays.toString(b));
    }
}

