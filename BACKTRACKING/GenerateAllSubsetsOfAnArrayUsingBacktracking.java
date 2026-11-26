/*
Question	Simple answer
1. What is backtracking?	Choose, explore, undo and try another choice.
2. Why do we use recursion?	To explore choices repeatedly for each element.
3. What is the base case?	Stop when all elements are processed.
4. Why do we use index + 1?	To move to the next element.

How many subsets are possible for an array of size N?
2^N

TC:O(N \times 2^N)

SC:O(N)

. Is backtracking the same as recursion?

No.
- Recursion is a technique where a method calls itself.
- Backtracking uses recursion (commonly) to explore choices and undo them when exploring alternatives.
*/

import java.util.*;

class Main {

    static void backtrack(int[] arr, int index, ArrayList<Integer> list) {

        if (index == arr.length) {
            System.out.println(list);
            return;
        }

        // Include current element
        list.add(arr[index]);
        backtrack(arr, index + 1, list);

        // Backtrack: remove current element
        list.remove(list.size() - 1);

        // Exclude current element
        backtrack(arr, index + 1, list);
    }

    public static void main(String[] args) {

        int[] arr = {1, 2};

        backtrack(arr, 0, new ArrayList<>());
    }
}