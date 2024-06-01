// 收集累加和等于aim的所有路径
// 测试链接 : https://leetcode.cn/problems/path-sum-ii/

import java.util.ArrayList;
import java.util.List;

public class pathSum {
    public static class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;
    }

    public static List<List<Integer>> pathsum(TreeNode root, int aim) {
        List<List<Integer>> ans = new ArrayList<>();
        if (root != null) {
            List<Integer> path = new ArrayList<>();
            f(root, aim, 0, path, ans);
        }
        return ans;
    }

    public static void f(TreeNode cur, int aim, int sum, List<Integer> path, List<List<Integer>> ans) {
        if (cur.left == null && cur.right == null) {
            if (cur.val + sum == aim) {
                path.add(cur.val);
                copy(path, ans);
                path.remove(path.size() - 1);
            }
        } else {
            path.add(cur.val);
            if (cur.left != null) { // 当前节点不为叶子节点的情况
                f(cur.left, aim, sum + cur.val, path, ans);
            }
            if (cur.right != null) {
                f(cur.right, aim, sum + cur.val, path, ans);
            }           
            path.remove(path.size() - 1);
        }
        
    }

    public static void copy(List<Integer> path, List<List<Integer>> ans) {
        List<Integer> buf = new ArrayList<>();
        for (Integer val : path) {
            buf.add(val); 
        }
        ans.add(buf);
    }
}
