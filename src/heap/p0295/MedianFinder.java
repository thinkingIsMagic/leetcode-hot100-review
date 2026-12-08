package heap.p0295;

import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/** 295. 数据流的中位数 */
public class MedianFinder {
    private final PriorityQueue<Integer> lower = new PriorityQueue<>(Comparator.reverseOrder());
    private final PriorityQueue<Integer> upper = new PriorityQueue<>();

    public MedianFinder() {
    }

    public void addNum(int num) {
        lower.add(num);
        upper.add(lower.remove());
        if (upper.size() > lower.size()) {
            lower.add(upper.remove());
        }
    }

    public double findMedian() {
        if (lower.size() > upper.size()) {
            return lower.element();
        }
        return ((long) lower.element() + upper.element()) / 2.0;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        MedianFinder finder = new MedianFinder();
        finder.addNum(1);
        finder.addNum(2);
        double even = finder.findMedian();
        finder.addNum(3);
        System.out.println(List.of(even, finder.findMedian()));
    }
}
