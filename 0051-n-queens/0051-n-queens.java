class Solution {
    public List<List<String>> solveNQueens(int n) {
     List<List<String>> answer = new ArrayList<>();

        boolean[] columns = new boolean[n];
        boolean[] diagonal1 = new boolean[2 * n - 1];
        boolean[] diagonal2 = new boolean[2 * n - 1];

        backtrack(0, n, new ArrayList<>(), answer,
                columns, diagonal1, diagonal2);

        return answer;
    }

    private void backtrack(
            int row,
            int n,
            List<String> board,
            List<List<String>> answer,
            boolean[] columns,
            boolean[] diagonal1,
            boolean[] diagonal2) {

        if (row == n) {
            answer.add(new ArrayList<>(board));
            return;
        }

        for (int col = 0; col < n; col++) {
            int d1 = row - col + n - 1;
            int d2 = row + col;

            if (columns[col] || diagonal1[d1] || diagonal2[d2]) {
                continue;
            }

            char[] currentRow = new char[n];
            Arrays.fill(currentRow, '.');
            currentRow[col] = 'Q';

            columns[col] = true;
            diagonal1[d1] = true;
            diagonal2[d2] = true;
            board.add(new String(currentRow));

            backtrack(row + 1, n, board, answer,
                    columns, diagonal1, diagonal2);

            board.remove(board.size() - 1);
            columns[col] = false;
            diagonal1[d1] = false;
            diagonal2[d2] = false;
        } 
    }
}