package com.nchu.hot100.problem54;

import java.util.LinkedList;

class Solution {
    public int orangesRotting(int[][] grid) {
        int rl = grid.length, cl = grid[0].length,fresh = 0,minutes = 0;
        LinkedList<int[]> queue = new LinkedList<>();
        for (int i = 0; i < rl; i++) {
            for (int j = 0; j < cl; j++) {
                if (grid[i][j] == 1) {
                    fresh++;
                }
                if(grid[i][j] == 2) {
                    queue.offer(new int[]{i,j});
                }
            }
        }
        if(fresh == 0) {
            return 0;
        }
        int[][] directions = {{0,-1},{0,1},{1,0},{-1,0}};
        while(!queue.isEmpty() && fresh > 0) {
            int size = queue.size();
            for(int i = 0;i < size;i++) {
                int[] arr = queue.poll();
                for(int[] d : directions) {
                    int r = arr[0] + d[0];
                    int c = arr[1] + d[1];
                    if(r < 0 || c < 0 || r >= rl || c >= cl) {
                        continue;
                    }
                    if(grid[r][c] == 1) {
                        grid[r][c] = 2;
                        queue.offer(new int[]{r,c});
                        fresh--;
                    }
                }
            }
            minutes++;
        }
        return fresh > 0 ? -1 : minutes;
    }
}
