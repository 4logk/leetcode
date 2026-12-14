package com.nchu.hot100.problem61;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

class Solution {
    List<String> ans = new ArrayList<>();
    StringBuilder path = new StringBuilder();
    public List<String> generateParenthesis(int n) {
        backtrack(n,0,0);
        return ans;
    }

    private void backtrack(int n,int open,int close) {
        if(open == n && close == n) {
            ans.add(path.toString());
            return;
        }
        if(open < n) {
            path.append("(");
            backtrack(n,open + 1,close);
            path.deleteCharAt(path.length() - 1);
        }
        if(close < open) {
            path.append(")");
            backtrack(n,open,close + 1);
            path.deleteCharAt(path.length() - 1);
        }
    }
}
