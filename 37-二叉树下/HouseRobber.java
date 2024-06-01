// 二叉树打家劫舍问题
// 测试链接 : https://leetcode.cn/problems/house-robber-iii/


public class HouseRobber {
    public static class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;
    }

    public static int rob(TreeNode root) {
        f(root);
        return Math.max(yes, no);
    }

    // 完成了x子树的遍历返回之后，yes是x子树在偷头节点的情况下，最大的收益
    public static int yes;
    
    // 在不偷头节点的情况下，最大的收益
    public static int no;

    public static void f(TreeNode root) {
        if (root == null) {
            yes = 0;
            no = 0;
        } else {
            int y = root.val;
            int n = 0;
            f(root.left);
            y += no;
            n += Math.max(yes, no);
            f(root.right);
            y += no;
            n += Math.max(yes, no);
            yes = y;
            no = n;
        }
    }
}
