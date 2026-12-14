package com.nchu.hot100.problem62;

class Solution {
    private boolean visited[][];
    public boolean exist(char[][] board, String word) {
        int row = board.length;
        int col = board[0].length;
        visited = new boolean[row][col];
        for(int i = 0;i < row;i++) {
            for(int j = 0;j < col;j++) {
                if(dfs(board,word,i,j,0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int i, int j, int k) {
        if(k == word.length()) {
            return true;
        }
        if(i < 0 || j < 0 || i >= board.length || j >= board[0].length) {
            return false;
        }
        if(word.charAt(k) != board[i][j] || visited[i][j]) {
            return false;
        }
        k++;
        visited[i][j] = true;
        boolean res = dfs(board,word,i + 1,j,k) ||
                dfs(board,word,i - 1,j,k) ||
                dfs(board,word,i,j + 1,k) ||
                dfs(board,word,i,j - 1,k);
        visited[i][j] = false;
        k--;
        return res;
    }
}