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
    int sum=0;
    public int sumOfLeftLeaves(TreeNode root) {    
        f(root);
        return sum;    
    }
    private void f(TreeNode node){
        if(node==null) return;
        if(node.left!=null && node.left.left == null && node.left.right == null) sum+=node.left.val;

        f(node.left);
        f(node.right);
    }
}