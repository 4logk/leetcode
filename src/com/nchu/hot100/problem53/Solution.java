package com.nchu.hot100.problem53;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

class Solution {
    public int numIslands(char[][] grid) {
        int ans = 0,r = grid.length,c = grid[0].length;
        for(int i = 0;i < r;i++) {
            for(int j = 0;j < c;j++) {
                if(grid[i][j] == '1') {
                    ans++;
                    dfs(grid,i,j);
                }
            }
        }
        return ans;
    }

    private void dfs(char[][] grid, int r, int c) {
        int nr = grid.length,nc = grid[0].length;
        if(r < 0 || c < 0 || r >= nr || c >= nc || grid[r][c] == '0') {
            return;
        }
        grid[r][c] = '0';
        dfs(grid,r,c - 1);
        dfs(grid,r,c + 1);
        dfs(grid,r - 1,c);
        dfs(grid,r + 1,c);
    }
}
