/*
Approach: Backtracking (Try → Place → Recurse → Undo)

Select the current word using words[index].
Check every cell in the grid.
Check whether the word fits horizontally.
If it fits, place the word.
Call recursion for the next word (index + 1).
If recursion fails, undo the placement.
Repeat the same process vertically.
If all words are placed, return true.

Time Complexity: Exponential — tries different positions and directions for each word.
Space Complexity: O(W + L) — recursion depth for W words and temporary placement arrays of word length L (excluding the grid and input).
*/


import java.util.*;

public class Main {

    static boolean canPlaceHorizontal(char[][] grid, String word, int row, int col) {

        if (col + word.length() > 10) {
            return false;
        }

        for (int i = 0; i < word.length(); i++) {
            if (grid[row][col + i] != '-' &&
                grid[row][col + i] != word.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    static boolean canPlaceVertical(char[][] grid, String word, int row, int col) {

        if (row + word.length() > 10) {
            return false;
        }

        for (int i = 0; i < word.length(); i++) {
            if (grid[row + i][col] != '-' &&
                grid[row + i][col] != word.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    static boolean[] placeHorizontal(char[][] grid, String word, int row, int col) {

        boolean[] placed = new boolean[word.length()];

        for (int i = 0; i < word.length(); i++) {
            if (grid[row][col + i] == '-') {
                grid[row][col + i] = word.charAt(i);
                placed[i] = true;
            }
        }

        return placed;
    }

    static boolean[] placeVertical(char[][] grid, String word, int row, int col) {

        boolean[] placed = new boolean[word.length()];

        for (int i = 0; i < word.length(); i++) {
            if (grid[row + i][col] == '-') {
                grid[row + i][col] = word.charAt(i);
                placed[i] = true;
            }
        }

        return placed;
    }

    static void removeHorizontal(char[][] grid, boolean[] placed, int row, int col) {

        for (int i = 0; i < placed.length; i++) {
            if (placed[i]) {
                grid[row][col + i] = '-';
            }
        }
    }

    static void removeVertical(char[][] grid, boolean[] placed, int row, int col) {

        for (int i = 0; i < placed.length; i++) {
            if (placed[i]) {
                grid[row + i][col] = '-';
            }
        }
    }

    static boolean solve(char[][] grid, String[] words, int index) {

        if (index == words.length) {
            return true;
        }

        String word = words[index];

        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {

                // Try horizontal
                if (canPlaceHorizontal(grid, word, row, col)) {

                    boolean[] placed =
                        placeHorizontal(grid, word, row, col);

                    if (solve(grid, words, index + 1)) {
                        return true;
                    }

                    removeHorizontal(grid, placed, row, col);
                }

                // Try vertical
                if (canPlaceVertical(grid, word, row, col)) {

                    boolean[] placed =
                        placeVertical(grid, word, row, col);

                    if (solve(grid, words, index + 1)) {
                        return true;
                    }

                    removeVertical(grid, placed, row, col);
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char[][] grid = new char[10][10];

        for (int i = 0; i < 10; i++) {
            grid[i] = sc.next().toCharArray();
        }

        String[] words = sc.next().split(";");

        boolean result = solve(grid, words, 0);

        if (result) {
            for (int i = 0; i < 10; i++) {
                System.out.println(new String(grid[i]));
            }
        } else {
            System.out.println("No solution found");
        }

        sc.close();
    }
}
