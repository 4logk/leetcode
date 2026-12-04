package com.nchu.hot100.problem51;

import java.util.LinkedList;

class Solution {
/*    public int[] dailyTemperatures(int[] temperatures) {
        int length = temperatures.length;
        int[] ans = new int[length];
        for(int i = 0;i < length;i++) {
            for(int j = i + 1;j < length;j++) {
                if(temperatures[j] > temperatures[i]) {
                    ans[i] = j - i;
                    break;
                }
            }
        }
        return ans;
    }*/
    public int[] dailyTemperatures(int[] temperatures) {
        int length = temperatures.length;
        int[] ans = new int[length];
        LinkedList<Integer> stack = new LinkedList<>();
        for(int i = 0;i < length;i++) {
            while(!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                Integer index = stack.pop();
                ans[index] = i - index;
            }
            stack.push(i);
        }
        return ans;
    }
}
