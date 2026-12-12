class Solution {
    public void flatten(TreeNode root) {

        List<TreeNode> list = new ArrayList<>();

        // Step 1: Store nodes in preorder
        preorder(root, list);

        // Step 2: Rearrange pointers
        for (int i = 0; i < list.size() - 1; i++) {

            TreeNode curr = list.get(i);
            TreeNode next = list.get(i + 1);

            curr.left = null;
            curr.right = next;
        }

        // Last node
        if (!list.isEmpty()) {
            TreeNode last = list.get(list.size() - 1);
            last.left = null;
            last.right = null;
        }
    }

    void preorder(TreeNode root, List<TreeNode> list) {

        if (root == null) return;

        list.add(root);

        preorder(root.left, list);
        preorder(root.right, list);
    }
}