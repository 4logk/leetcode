package com.nchu.hot100.problem48;

import com.nchu.hot100.problem8.TreeNode;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    int ans = 0;
    public int pathSum(TreeNode root, int targetSum) {
        return 0;

    }
    public int help(TreeNode root, int targetSum) {
        int sum = 0;
        if(root == null) {
            return sum;
        }
        sum += root.val;
        int leftSum = help(root.left,targetSum);
        int rightSum = help(root.right,targetSum);
        if(sum + leftSum == targetSum) {
            ans++;
        }
        return 0;
    }
}
