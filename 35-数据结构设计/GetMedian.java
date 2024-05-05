import java.util.PriorityQueue;

public class GetMedian {
    class MedianFinder {
        // 小根堆
        public PriorityQueue<Integer> minHeap;

        // 大根堆
        public PriorityQueue<Integer> maxHeap;
    
        public MedianFinder() {
            this.minHeap = new PriorityQueue<>((a, b) -> (a - b));
            this.maxHeap = new PriorityQueue<>((a, b) -> (b - a));
        }

        public void addNum(int val) {
            if (this.maxHeap.isEmpty() || val <= maxHeap.peek()) {
                maxHeap.add(val);
            } else {
                minHeap.add(val);
            }
            balance();
        }

        public double findMedian() {
            if (maxHeap.size() == minHeap.size()) {
                return (double)((maxHeap.peek() + minHeap.peek()) / 2);
            } else {
                return maxHeap.size() > minHeap.size() ? maxHeap.peek() : minHeap.peek();
            }
        }

        private void balance() {
            if (Math.abs(maxHeap.size() - minHeap.size()) == 2) {
                if (maxHeap.size() > minHeap.size()) {
                    minHeap.add(maxHeap.remove());
                } else {
                    maxHeap.add(minHeap.remove());
                }
            }
        }
    }
}
