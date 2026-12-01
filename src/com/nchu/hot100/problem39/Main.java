package com.nchu.hot100.problem39;

import com.nchu.hot100.problem8.TreeNode;

public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();
        TreeNode root = new TreeNode(3);
        TreeNode left = new TreeNode(1);
        TreeNode right = new TreeNode(4);
        root.left = left;
        root.right = right;
        left.right = new TreeNode(2);
        solution.kthSmallest(root,2);
    }
}
