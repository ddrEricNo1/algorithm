// 测试链接 : https://www.nowcoder.com/practice/7c4559f138e74ceb9ba57d76fd169967
import java.util.HashMap;

public class setAll功能的哈希表 {
    public static HashMap<Integer, int[]> map = new HashMap<>();
    public static int setAllTime = -1;
    public static int setAllValue = 0;
    public static int cnt;  // 全局的时间戳

    // 添加元素的方法
    public static void put(int k , int v) {
        // 当前哈希表中存在这个key
        if (map.containsKey(k)) {
            int[] value = map.get(k);
            value[0] = v;
            value[1] = cnt++;
        } else {
            map.put(k, new int[]{v, cnt++});
        }
    }

    public static void setAll(int v) {
        setAllValue = v;
        setAllTime = cnt++;
    }

    public static int get(int k) {
        if (!map.containsKey(k)) {
            return -1;
        }
        int[] value = map.get(k);
        if (value[1] <= setAllTime) {
            return setAllValue;
        } else {
            return value[0];
        }
    }
}
