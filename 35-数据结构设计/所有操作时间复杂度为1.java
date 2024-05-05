import java.util.HashSet;

public class 所有操作时间复杂度为1 {
    class AllOne {
        class Bucket {
            public HashSet<String> set;
            public int cnt;
            public Bucket last;
            public Bucket next;

            public Bucket(String s, int c) {
                set = new HashSet<>();
                set.add(s);
                cnt = c;
            }
        }

        // 插入到左边的桶的右边
        private void insert()
    }
}
