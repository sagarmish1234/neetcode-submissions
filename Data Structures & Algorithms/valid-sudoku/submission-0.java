class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (!validRowCol(board, i, j)) {
                    return false;
                }
            }
        }
        if (!validBox(board, 0, 0, 2, 2))
            return false;
        if (!validBox(board, 0, 3, 2, 5))
            return false;
        if (!validBox(board, 0, 6, 2, 8))
            return false;
        if (!validBox(board, 3, 0, 5, 2))
            return false;
        if (!validBox(board, 3, 3, 5, 5))
            return false;
        if (!validBox(board, 3, 6, 5, 8))
            return false;
        if (!validBox(board, 6, 0, 8, 2))
            return false;
        if (!validBox(board, 6, 3, 8, 5))
            return false;
        if (!validBox(board, 6, 6, 8, 8))
            return false;

        return true;
    }

    private boolean validRowCol(char[][] board, int i, int j) {
        boolean[] row = new boolean[10];
        boolean[] col = new boolean[10];
        for (int r = 0; r < board.length; r++) {
            if (board[r][j] == '.')
                continue;
            if (row[board[r][j] - '1']) {
                return false;
            }
            row[board[r][j] - '1'] = true;
        }
        for (int c = 0; c < board[i].length; c++) {
            if (board[i][c] == '.')
                continue;
            if (col[board[i][c] - '1']) {
                return false;
            }
            col[board[i][c] - '1'] = true;
        }
        return true;
    }
    private boolean validBox(char[][] board, int i, int j, int p, int q) {
        boolean[] row = new boolean[10];
        for (int r = i; r <= p; r++) {
            for (int c = j; c <= q; c++) {
                if (board[r][c] == '.')
                    continue;
                if (row[board[r][c] - '1']) {
                    return false;
                }
                row[board[r][c] - '1'] = true;
            }
        }
        return true;
    }
}
