package com.nchu.hot100.problem46;

import com.nchu.hot100.problem8.TreeNode;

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
    public void flatten(TreeNode root) {
        LinkedList<TreeNode> queue = new LinkedList<>();
        help(root,queue);
        TreeNode dummyHead = new TreeNode(0);
        TreeNode head = queue.poll();
        dummyHead.right = head;
        while(!queue.isEmpty()) {
            TreeNode node = queue.poll();
            head.right = node;
            head.left = null;
            head = node;
        }
    }
    public void help(TreeNode root,LinkedList<TreeNode> queue) {
        if(root == null) {
            return;
        }
        queue.offer(root);
        help(root.left,queue);
        help(root.right,queue);
    }
}
