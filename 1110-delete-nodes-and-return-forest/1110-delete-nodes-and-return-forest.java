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
    HashSet<Integer> s=new HashSet<>();
    List<TreeNode> ans=new ArrayList<>();
    public List<TreeNode> delNodes(TreeNode root, int[] to_delete) {
        for(int i=0;i<to_delete.length;i++){
            s.add(to_delete[i]);
        }
        helper(root,true);
        return ans;
    }
    private TreeNode helper(TreeNode node,boolean is_root){
        if(node==null) return null;
        boolean delete=s.contains(node.val);
        if(is_root && !delete) ans.add(node);
        node.left=helper(node.left,delete);
        node.right=helper(node.right,delete);
        return delete?null:node;
    }
}