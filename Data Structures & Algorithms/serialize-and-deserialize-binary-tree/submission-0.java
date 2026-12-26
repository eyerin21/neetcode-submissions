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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        List<String> ans = new ArrayList<>();
        dfsSerialize(root,ans);
        return String.join(",",ans);
    }

    public void dfsSerialize(TreeNode root, List<String> ans){
        if(root == null){
            ans.add("N");
            return;
        }

        ans.add(String.valueOf(root.val));
        dfsSerialize(root.left,ans);
        dfsSerialize(root.right,ans);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        Queue<String> q = new ArrayDeque<>(Arrays.asList(data.split(",")));
        return dfsDeserialize(q);
    }

    public TreeNode dfsDeserialize(Queue<String> q){
        String token = q.poll();
        if(token.equals("N")){
            return null;
        }

        TreeNode node = new TreeNode(Integer.parseInt(token));
        node.left = dfsDeserialize(q);
        node.right = dfsDeserialize(q);
        return node;
    }
}
