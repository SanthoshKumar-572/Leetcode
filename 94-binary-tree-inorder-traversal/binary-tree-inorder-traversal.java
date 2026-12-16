import java.util.*;

class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        helper(root, ans);
        return ans;
    }

    public void helper(TreeNode root, List<Integer> ans) {
        if (root == null) {
            return;
        }

        // Left
        helper(root.left, ans);

        // Root
        ans.add(root.val);

        // Right
        helper(root.right, ans);
    }
}