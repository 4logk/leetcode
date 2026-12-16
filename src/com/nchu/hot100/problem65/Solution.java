package com.nchu.hot100.problem65;

class Solution {
    public int[] searchRange(int[] nums, int target) {
        int left = findLeft(nums, target);
        if(left == -1) {
            return new int[]{-1,-1};
        }
        int right = findRight(nums,target);
        return new int[]{left,right};
    }

    private int findRight(int[] nums, int target) {
        int left = 0,right = nums.length - 1,ans = -1;
        while(left <= right) {
            int mid = left + ((right - left) >> 1);
            if(nums[mid] == target) {
                ans = mid;
                left = mid + 1;
            } else if(nums[mid] > target) {
                right = mid - 1;
            } else if(nums[mid] < target) {
                left = mid + 1;
            }
        }
        return ans;
    }

    private int findLeft(int[] nums,int target) {
        int left = 0,right = nums.length - 1,ans = -1;
        while(left <= right) {
            int mid = left + ((right - left) >> 1);
            if(nums[mid] == target) {
                ans = mid;
                right = mid - 1;
            } else if(nums[mid] > target) {
                right = mid - 1;
            } else if(nums[mid] < target) {
                left = mid + 1;
            }
        }
        return ans;
    }
}
