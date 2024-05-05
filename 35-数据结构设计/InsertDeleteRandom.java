// 测试链接 : https://leetcode.cn/problems/insert-delete-getrandom-o1/

import java.util.ArrayList;
import java.util.HashMap;

public class InsertDeleteRandom {
    class RandomizedSet {
        public HashMap<Integer, Integer> map;
        public ArrayList<Integer> arr;
        public RandomizedSet() {
            this.map = new HashMap<>();
            this.arr = new ArrayList<>();
        }

        public boolean insert(int val) {
            if (map.containsKey(val)) {
                return false;
            }
            map.put(val, arr.size());
            arr.add(val);
            return true;
        }
    }
    
}
