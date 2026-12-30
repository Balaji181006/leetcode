class Solution {
    private List<Integer> helper(TreeNode root, List<Integer> list) {
        if (root == null) {
            return list;
        }

        helper(root.left, list);
        helper(root.right, list);
        list.add(root.val);

        return list;
    }
     public List<Integer> postorderTraversal(TreeNode root) {
        return helper(root, new ArrayList<>());
    }
}