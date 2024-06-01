// 二叉树的锯齿形状遍历 
// 测试链接 : https://leetcode.cn/problems/binary-tree-zigzag-level-order-traversal/

import java.util.ArrayList;
import java.util.List;

public class ZigzagLevelOrderTraversal {
    public static class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;
    }
    
    public static int MAXN = 2001;
    public static TreeNode[] queue = new TreeNode[MAXN];

    // 队列的最左和最右
    public static int l, r;
    public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if (root == null) {
            return ans;
        }

        boolean reverse = false;

        while (l < r) {
            int size = r - l;
            ArrayList<Integer> list = new ArrayList<Integer>();
            
            // j是步长
            for (int i = reverse ? r - 1 : l, j = reverse ? - 1 : 1, k = 0; k < size; i += j, k++) {
                TreeNode cur = queue[i];
                list.add(cur.val);
            }
            for (int i = 0; i < size; i++) {
                TreeNode cur = queue[l++];
                if (cur.left != null) {
                    queue[r++] = cur.left;
                }
                if (cur.right != null) {
                    queue[r++] = cur.right;
                }
            }
            ans.add(list);
            reverse = !reverse;
        }
        return ans;
    }
    
}
