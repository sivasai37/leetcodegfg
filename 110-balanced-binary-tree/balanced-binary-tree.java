class Solution {
    public boolean isBalanced(TreeNode root) {
        return func(root) != -1;
    }

    int func(TreeNode root) {

        if (root == null)
            return 0;

        int lh = func(root.left);
        int rh = func(root.right);

        // If any subtree is unbalanced
        if (lh == -1 || rh == -1)
            return -1;

        // Height difference must not exceed 1
        if (Math.abs(lh - rh) > 1)
            return -1;

        return 1 + Math.max(lh, rh);
    }
}