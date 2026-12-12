/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    void markParents(HashMap<TreeNode, TreeNode> h, TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            TreeNode curr = q.poll();
            if (curr.left != null) {
                h.put(curr.left, curr);
                q.add(curr.left);
            }
            if (curr.right != null) {
                h.put(curr.right, curr);
                q.add(curr.right);
            }
        }
    }

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        HashMap<TreeNode, TreeNode> parent = new HashMap<>();
        HashSet<TreeNode> set = new HashSet<>();
         Queue<TreeNode> q = new LinkedList<>();
        markParents(parent, root);
        set.add(target);  
        q.add(target);
        int dist = 0;
        while (!q.isEmpty()) {
            int size = q.size();
            if (dist == k)
                break;
            dist++;
            for (int i = 0; i < size; i++) {
                TreeNode curr = q.poll();

                if (curr.left != null && !set.contains(curr.left)) {
                    set.add(curr.left);
                    q.add(curr.left);
                }
                if (curr.right != null && !set.contains(curr.right)) {
                    set.add(curr.right);
                    q.offer(curr.right);
                }
                TreeNode par = parent.get(curr);
                if (par != null && !set.contains(par)) {
                    set.add(par);
                    q.offer(par);
                }

            }

        }

        List<Integer> ls = new ArrayList<>();
        while (!q.isEmpty()) {
            TreeNode d = q.poll();
            ls.add(d.val);
        }
        return ls;
    }
}