package com.nchu.hot100.problem48;

import com.nchu.hot100.problem8.TreeNode;

import java.util.HashMap;
import java.util.LinkedList;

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
    public int pathSum(TreeNode root, long targetSum) {
        HashMap<Long,Integer> map = new HashMap<>();
        map.put(0L,1);
        dfs(map,0,targetSum,root);
        return ans;
    }

    private void dfs(HashMap<Long, Integer> map, long curSum, long targetSum, TreeNode root) {
        if(root == null) {
            return;
        }
        ans += map.getOrDefault(targetSum - root.val,0);
        curSum += root.val;
        map.put(curSum,map.getOrDefault(curSum,0) + 1);
        dfs(map,curSum,targetSum - curSum,root.left);
        dfs(map,curSum,targetSum - curSum,root.right);
        map.put(curSum,map.getOrDefault(curSum,0) - 1);
    }
}
