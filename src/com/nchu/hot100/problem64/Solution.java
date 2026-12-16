package com.nchu.hot100.problem64;

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = matrix.length;
        int col = matrix[0].length;
        int left = 0,right = row * col - 1;
        while(left <= right) {
            int mid = left + (right - left) / 2;
            int i = mid / col;
            int j = mid % col;
            if(matrix[i][j] == target) {
                return true;
            }
            if(matrix[i][j] < target) {
                left = mid + 1;
            } else if(matrix[i][j] > target) {
                right = mid - 1;
            }
        }
        return false;
    }
}
