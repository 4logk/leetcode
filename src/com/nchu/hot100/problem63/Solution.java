package com.nchu.hot100.problem63;

import java.util.ArrayList;
import java.util.List;

class Solution {
    List<List<String>> ans;
    List<String> path;
    public List<List<String>> partition(String s) {
        ans = new ArrayList<>();
        path = new ArrayList<>();
        dfs(s,0);
        return ans;
    }

    private void dfs(String s, int start) {
        if(start == s.length()) {
            ans.add(new ArrayList<>(path));
            return;
        }
        for(int end = start;end < s.length();end++) {
            if(!isHuiWenStr(s.substring(start,end + 1))) {
                continue;
            }
            path.add(s.substring(start,end + 1));
            dfs(s,end + 1);
            path.remove(path.size() - 1);
        }
    }

    private boolean isHuiWenStr(String s) {
        int left = 0,right = s.length() - 1;
        while(left < right) {
            if(s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}