package com.nchu.hot100.problem69;

import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        ArrayList<Integer>[] bucket = new ArrayList[nums.length + 1];
        HashMap<Integer, Integer> map = new HashMap<>(nums.length);
        for(int num : nums) {
            map.put(num,map.getOrDefault(num,0) + 1);
        }
        Set<Map.Entry<Integer, Integer>> entries = map.entrySet();
        for(Map.Entry entry : entries) {
            if(bucket[(int) entry.getValue()] == null) {
                bucket[(int) entry.getValue()] = new ArrayList<>();
            }
            bucket[(int) entry.getValue()].add((Integer) entry.getKey());
        }
        int[] ans = new int[k];
        int index = 0;
        for (int i = bucket.length - 1; i >= 1 && index < k; i--) {
            if(bucket[i] != null) {
                for(int num : bucket[i]) {
                    ans[index++] = num;
                    if(index == k) {
                        break;
                    }
                }
            }
        }
        return ans;
    }
}
