package com.nchu.hot100.problem68;

import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

class Solution {
/*    public int findKthLargest(int[] nums, int k) {
        Arrays.sort(nums);
        return nums[nums.length - k];
    }*/
    public int findKthLargest(int[] nums, int k) {
        int left = 0,right = nums.length - 1,target = k - 1;
        while(left <= right) {
            int pivot = nums[ThreadLocalRandom.current().nextInt(left,right + 1)],lt = left,gt = right,i = left;
            while(i <= gt) {
                if(nums[i] > pivot) {
                    swap(nums,i,lt);
                    i++;
                    lt++;
                } else if(nums[i] < pivot) {
                    swap(nums,i,gt);
                    gt--;
                } else {
                    i++;
                }
            }
            if(target < lt) {
                right = lt - 1;
            } else if(target > gt) {
                left = gt + 1;
            }
            else {
                return nums[target];
            }
        }
        return -1;
    }
    private void swap(int[] nums,int i,int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public void quickSort(int[] nums) {
    }
}
