package com.nchu.hot100.problem60;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    List<Integer> path = new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        backtrack(candidates,target,0,0);
        return ans;
    }

    private void backtrack(int[] candidates, int target, int start, int sum) {
        if(target == sum) {
            ans.add(new ArrayList<>(path));
            return;
        }
        if(target < sum) {
            return;
        }
        for(int i = start;i <candidates.length;i++) {
            path.add(candidates[i]);
            sum += candidates[i];
            backtrack(candidates,target,i,sum);
            sum -= path.get(path.size() - 1);
            path.remove(path.size() - 1);
        }

    }
}