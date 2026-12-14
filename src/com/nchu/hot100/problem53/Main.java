package com.nchu.hot100.problem53;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        char num1 = '1';
        char num2 = '2';
        char[] ch = {num1,num2};
        StringBuilder stringBuilder = new StringBuilder();
        for(char c : ch) {
            stringBuilder.append(c);
        }
//        String str = Arrays.toString(ch);
//        String newStr = new String("hello");
        System.out.println(stringBuilder);
    }
}
