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
    class Pair{
        TreeNode node;
        int maxSoFar;

        Pair(TreeNode root, int max){
            this.node = root;
            this.maxSoFar = max;
        }
    }
    public int goodNodes(TreeNode root) {
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root,-101));
        int cnt = 0;

        while(!q.isEmpty()){
            Pair p = q.poll();
            TreeNode n = p.node;
            int max = p.maxSoFar;

            if(n.val >= max)
                cnt++;

            if(n.left != null)
                q.add(new Pair(n.left,Math.max(max,n.val)));
            if(n.right != null)
                q.add(new Pair(n.right,Math.max(max,n.val)));
        }
        return cnt;
    }
}
