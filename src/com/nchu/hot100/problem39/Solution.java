package com.nchu.hot100.problem39;

import com.nchu.hot100.problem8.TreeNode;

import java.util.ArrayList;
import java.util.List;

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
    public int kthSmallest(TreeNode root, int k) {
        ArrayList<Integer> ans = new ArrayList<>();
        help(ans,root);
        return ans.get(k - 1);
    }
    public void help(List<Integer> ans,TreeNode root) {
        if(root == null) {
            return;
        }
        help(ans,root.left);
        ans.add(root.val);
        help(ans,root.right);
    }
}
