class Solution {
    public boolean isValidSudoku(char[][] board) {
        record Pair(int row, int col) {};
        var gridMap = new HashMap<Pair, Set<Character>>();
        for (int i = 0; i < 9; i++) {
            var rowSet = new HashSet<Character>();
            var colSet = new HashSet<Character>();
            for (int j = 0; j < 9; j++) {

                if (board[i][j] != '.') {
                    if (!rowSet.add(board[i][j])) {
                        return false;
                    }

                    Pair key = new Pair(i/3, j/3);
                    Set<Character> valueSet = gridMap.computeIfAbsent(key, k -> new HashSet<>());
                    if (!valueSet.add(board[i][j])) {
                        return false;
                    }
                }


                if (board[j][i] != '.') {
                    if (!colSet.add(board[j][i])) {
                        return false;
                    }
                }

            }

        }

        return true;
    }
}
