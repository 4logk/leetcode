package com.nchu.hot100.problem67;

class Solution {
    public int findMin(int[] nums) {
        int left = 0,right = nums.length - 1,ans = Integer.MAX_VALUE;
        while(left <= right) {
            int mid = left + ((right - left) >> 1);
            if(nums[mid] >= nums[left]) {
                ans = Math.min(nums[left],ans);
                left = mid + 1;
            } else {
                ans = Math.min(nums[mid],ans);
                right = mid - 1;
            }
        }
        return ans;
    }
}
