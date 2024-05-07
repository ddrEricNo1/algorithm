// 测试链接 : https://leetcode.cn/problems/insert-delete-getrandom-o1/

import java.util.ArrayList;
import java.util.HashMap;

public class InsertDeleteRandom {
    class RandomizedSet {
        // key是数值, value是arr中的索引
        public HashMap<Integer, Integer> map;
        public ArrayList<Integer> arr;

        public RandomizedSet() {
            this.map = new HashMap<>();
            this.arr = new ArrayList<>();
        }

        // 如果当前结构中不存在val,则加入到结构中
        public boolean insert(int val) {
            if (map.containsKey(val)) {
                return false;
            }
            // 如果当前没有这个val, 就加入到arr的尾部
            map.put(val, arr.size());
            arr.add(val);
            return true;
        }

        // 如果当前结构中存在val, 则从结构中删除
        public boolean remove(int val) {
            if (!map.containsKey(val)) {
                return false;
            } else {
                int valIndex = map.get(val);
                int endValue = arr.get(arr.size() - 1);
                map.put(endValue, valIndex);
                arr.set(valIndex, endValue);
                map.remove(val);
                arr.remove(arr.size() - 1);
                return true;
            }
        }

        public int getRandom() {
            return arr.get((int)(Math.random() * arr.size()));
        }
    }
    
}
