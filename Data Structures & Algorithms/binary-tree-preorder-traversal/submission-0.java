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
    List<Integer> ans;
    public List<Integer> preorderTraversal(TreeNode root) {
        ans = new ArrayList<>();
        preOrder(root);
        return ans;
    }

    public void preOrder(TreeNode node){
        if(node == null)
            return;

        ans.add(node.val);
        if(node.left != null)
            preOrder(node.left);
        if(node.right != null)
            preOrder(node.right);
    }
}