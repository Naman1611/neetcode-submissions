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
    int diameter = 0;
    public int diameterOfBinaryTree(TreeNode root) {

        solve(root);
        return diameter;
        
    }

    int solve(TreeNode root){
        if(root == null) return 0;
        int left_depth = solve(root.left);
        int right_depth = solve(root.right);

        int d = left_depth + right_depth;
        diameter = Math.max(d, diameter);
        return Math.max(left_depth, right_depth) + 1;
    }
}
