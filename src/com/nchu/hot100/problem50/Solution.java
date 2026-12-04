package com.nchu.hot100.problem50;

import java.util.Stack;

class Solution {
    public String decodeString(String s) {
        Stack<StringBuilder> strStack = new Stack<>();
        Stack<Integer> numStack = new Stack<Integer>();
        int curNum = 0;
        StringBuilder curStr = new StringBuilder();
        char[] charArray = s.toCharArray();
        for(char ch : charArray) {
            if(Character.isDigit(ch)) {
                curNum = curNum * 10 + Character.getNumericValue(ch);
            } else if(ch == '[') {
                numStack.push(curNum);
                curNum = 0;
                strStack.push(curStr);
                curStr = new StringBuilder();
            } else if(ch == ']') {
                StringBuilder preStr = strStack.pop();
                Integer k = numStack.pop();
                for(int i = 0;i < k;i++) {
                    preStr.append(curStr);
                }
                curStr = preStr;
            } else {
                curStr.append(ch);
            }
        }
        return curStr.toString();
    }
}
