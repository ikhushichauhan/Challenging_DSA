class Solution {

    List<List<String>> result = new ArrayList<>();

    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];

        for (char[] row : board)
            Arrays.fill(row, '.');

        boolean[] cols = new boolean[n];
        boolean[] diag1 = new boolean[2 * n];  
        boolean[] diag2 = new boolean[2 * n]; 

        backtrack(0, board, cols, diag1, diag2, n);
        return result;
    }

    void backtrack(int row, char[][] board,
                   boolean[] cols, boolean[] diag1, boolean[] diag2, int n) {

 
        if (row == n) {
            result.add(construct(board));
            return;
        }

        for (int col = 0; col < n; col++) {

            if (cols[col] || diag1[row + col] || diag2[row - col + n])
                continue;

            board[row][col] = 'Q';
            cols[col] = diag1[row + col] = diag2[row - col + n] = true;

            backtrack(row + 1, board, cols, diag1, diag2, n);

            board[row][col] = '.';
            cols[col] = diag1[row + col] = diag2[row - col + n] = false;
        }
    }

    List<String> construct(char[][] board) {
        List<String> sol = new ArrayList<>();
        for (char[] row : board)
            sol.add(new String(row));
        return sol;
    }
}