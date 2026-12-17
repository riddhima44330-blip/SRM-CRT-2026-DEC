/* public class TreeNode {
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
    public int maxDepth(TreeNode root) {
        return level(root);
    }

    public int level(TreeNode root) {
        if(root==null) return 0;

        int leftHeight = 1 + level(root.left);
        int rightHeight = 1 + level(root.right);
        return Math.max(leftHeight, rightHeight);
    }
}
