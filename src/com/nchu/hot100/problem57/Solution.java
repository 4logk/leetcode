package com.nchu.hot100.problem57;

import java.util.ArrayList;
import java.util.List;

class Solution {
    ArrayList<List<Integer>> ans;
    boolean[] used;
    ArrayList<Integer> integers;
    public List<List<Integer>> permute(int[] nums) {
        ans = new ArrayList<>();
        integers = new ArrayList<>();
        used = new boolean[nums.length];
        backtrace(nums);
        return ans;
    }

    private void backtrace(int[] nums) {
        if(integers.size() == nums.length) {
            ans.add(new ArrayList<>(integers));
            return;
        }
        for(int i = 0;i < nums.length;i++) {
            if(used[i]) {
                continue;
            }
            integers.add(nums[i]);
            used[i] = true;
            backtrace(nums);
            used[i] = false;
            integers.remove(integers.size() - 1);
        }
    }
}
