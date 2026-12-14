package com.nchu.hot100.problem59;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

class Solution {
    List<String> ans = new ArrayList<>();
    String[] map = {",",",","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    public List<String> letterCombinations(String digits) {
        StringBuilder path = new StringBuilder();
        backtrack(digits,0,path);
        return ans;
    }

    private void backtrack(String digits, int start, StringBuilder path) {
        if(path.length() == digits.length()) {
            ans.add(new String(path));
            return;
        }
            String str = map[digits.charAt(path.length()) - '0'];
            for(int j = 0;j < str.length();j++) {
                path.append(str.charAt(j));
                backtrack(digits,start + 1,path);
                path.deleteCharAt(path.length() - 1);
            }
    }

}
