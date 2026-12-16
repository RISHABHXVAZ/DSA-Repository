/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {
    void preorder(TreeNode root, StringBuilder ans){
        if(root == null){
            ans.append("#,");
            return;
        }
        ans.append(root.val).append(",");
        preorder(root.left, ans);
        preorder(root.right, ans);
    }

    TreeNode func(String[] arr, int[] idx){
        if(idx[0] == arr.length || arr[idx[0]].equals("#")){ 
            idx[0] += 1;
            return null;
        }
        TreeNode newNode = new TreeNode(Integer.parseInt(arr[idx[0]++]));

        newNode.left = func(arr, idx);
        newNode.right = func(arr, idx);
        return newNode;
    }
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder ans = new StringBuilder();
        preorder(root, ans);
        return ans.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] arr = data.split(",");
        return func(arr, new int[]{0});
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));