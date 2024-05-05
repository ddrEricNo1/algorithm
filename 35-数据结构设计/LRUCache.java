public class LRUCache {
    // 双向链表+哈希表, 使用双向链表表示时间顺序, 而哈希表是为了帮助减少链表遍历的时间, 所以所有行为都是O(1)的时间复杂度
    class DoubleNode {
        public int key;
        public int value;
        public DoubleNode last;
        public DoubleNode next;
        public DoubleNode(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    class DoubleList {
        private DoubleNode head;
        private DoubleNode tail;
        public DoubleList() {
            this.head = null;
            this.tail = null;
        }

        public void addNode(DoubleNode newNode) {
            if (newNode == null) {
                return;
            }
            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.last = tail;
                this.tail = newNode;
            }
        }

        // 将链表中任意位置的元素移动到尾部
        public void moveNodeToTail(DoubleNode node) {
            // 已经在尾巴位置上，不需要进行更改
            if (tail == node) {
                return;
            }

            if (this.head == node) {
                this.head = node.next;
                this.head.last = null;
            } else {
                node.last.next = node.next;
                node.next.last = node.last; 
            }
            node.last = tail;
            node.next = null;
            this.tail.next = node;
            this.tail = node;
        }

        public DoubleNode removeHead() {
            if (head == null) {
                return null;
            }
            return null;
        }
    }

    // private HashMap<Integer, DoubleNode> map;

    public LRUCache(int capacity) {

    }

    public int get(int key) {
        return 0;
    }

    public void put(int key, int value) {

    }
}