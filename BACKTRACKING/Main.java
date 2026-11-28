
import java.util.*;

class Main {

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

                // Horizontal placement
                if (canPlaceHorizontal(grid, word, row, col)) {

                    boolean[] placed =
                        placeHorizontal(grid, word, row, col);

                    if (solve(grid, words, index + 1)) {
                        return true;
                    }

                    removeHorizontal(grid, placed, row, col);
                }

                // Vertical placement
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
