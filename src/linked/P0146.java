// 146. LRU 缓存 · 中等
// 力扣原文：https://leetcode.cn/problems/lru-cache/
// 题意：实现固定容量缓存。读取不存在的键返回 −1，新增超容量时淘汰最久未使用的键。成功读取或更新键会刷新使用顺序，get 和 put 要求平均常数时间。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package linked;

import java.util.List;

public class P0146 {
    static class LRUCache {
        public LRUCache(int capacity) {
            // TODO 自己实现。
            throw new UnsupportedOperationException("请先完成题目方法");
        }

        public int get(int key) {
            // TODO 自己实现。
            throw new UnsupportedOperationException("请先完成题目方法");
        }

        public void put(int key, int value) {
            // TODO 自己实现。
            throw new UnsupportedOperationException("请先完成题目方法");
        }
    }

    // 原文摘录：「请你设计并实现一个满足 LRU」…
    // 官方示例
    //   输入：["LRUCache", "put", "put", "get", "put", "get", "put", "get", "get", "get"]
    //         [[2], [1, 1], [2, 2], [1], [3, 3], [2], [4, 4], [1], [3], [4]]
    //   输出：[null, null, null, 1, null, -1, null, -1, 3, 4]

    // 本地示例的预期输出：[1, -1, 3]
    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        int first = cache.get(1);
        cache.put(3, 3);
        System.out.println(List.of(first, cache.get(2), cache.get(3)));
    }
}
