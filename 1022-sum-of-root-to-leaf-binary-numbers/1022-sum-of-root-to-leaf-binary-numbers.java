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
    int func(TreeNode node, int sum){
        
        if(node.left == null && node.right == null) return sum;
         int left = 0;
         int right = 0;
         if(node.left != null) left = func(node.left, 2*sum + node.left.val);
         if(node.right != null) right = func(node.right, 2*sum + node.right.val);
        return left + right;
    }
    public int sumRootToLeaf(TreeNode root) {
        return func(root, root.val);
    }
}