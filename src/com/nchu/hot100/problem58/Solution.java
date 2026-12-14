package com.nchu.hot100.problem58;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    List<Integer> list = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        backtrack(nums,0);
        return ans;
    }

    private void backtrack(int[] nums, int start) {
        ans.add(new ArrayList<>(list));
        for(int i = start;i < nums.length;i++) {
            list.add(nums[i]);
            backtrack(nums,i + 1);
            list.remove(list.size() - 1);
        }
    }
}