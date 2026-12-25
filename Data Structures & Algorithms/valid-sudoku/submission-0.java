class Solution {
    public boolean isValidSudoku(char[][] board) {
        // Track numbers in rows, columns and boxes
        boolean[][] rows = new boolean[9][9];
        boolean[][] cols = new boolean[9][9];
        boolean[][] boxes = new boolean[9][9];

        // Traverse the Sudoku board
        for (int r = 0; r < 9; r++) {

            for (int c = 0; c < 9; c++) {

                // Get current cell
                char num = board[r][c];

                // Skip empty cells
                if (num == '.') {
                    continue;
                }

                // Convert character into index (0 to 8)
                int digit = num - '1';

                // Calculate 3x3 box index
                int box = (r / 3) * 3 + (c / 3);

                // Check for duplicates
                if (rows[r][digit] ||
                    cols[c][digit] ||
                    boxes[box][digit]) {

                    return false;
                }

                // Mark digit as visited
                rows[r][digit] = true;
                cols[c][digit] = true;
                boxes[box][digit] = true;
            }
        }

        // No duplicates found
        return true;
    }
}
