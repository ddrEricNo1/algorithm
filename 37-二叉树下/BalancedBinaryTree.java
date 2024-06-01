public class BalancedBinaryTree {
    public static class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;
    }

    public static boolean balance;

    public static boolean isBalanced(TreeNode root) {
        balance = true;
        height(root);
        return balance;
    }

    public static int height(TreeNode cur) {
        if (!balance || cur == null) {
            return 0;
        }
        int lh = height(cur.left);
        int rh = height(cur.right);
        if (Math.abs(lh - rh) > 1) {
            balance = false;
        }
        return Math.max(lh, rh) + 1;
    }
}
