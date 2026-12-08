/*
 * 146. LRU 缓存 · 中等
 * 力扣原文与完整约束：https://leetcode.cn/problems/lru-cache/
 *
 * 原文摘录：「请你设计并实现一个满足 LRU」…
 * 题意：实现固定容量缓存。读取不存在的键返回 −1，新增超容量时淘汰最久未使用的键。成功读取或更新键会刷新使用顺序，get 和 put 要求平均常数时间。
 *
 * 官方示例
 *   输入：["LRUCache", "put", "put", "get", "put", "get", "put", "get", "get", "get"]
 *         [[2], [1, 1], [2, 2], [1], [3, 3], [2], [4, 4], [1], [3], [4]]
 *   输出：[null, null, null, 1, null, -1, null, -1, 3, 4]
 *
 * 1. 读题：输入是什么？求什么？哪些约束会影响解法？
 *    输入与目标：____________________________________
 *    关键约束和识别线索：____________________________
 *
 * 2. 先想最直接的做法。它重复算了什么，或者慢在哪里？
 *    暴力解与瓶颈：__________________________________
 *
 * 3. 从瓶颈找优化。可拆小问题、复用结果、缩小范围，还是能证明局部选择成立？
 *    我选择的做法：__________________________________
 *    为什么可行：____________________________________
 *
 * 4. 选一个小输入手推 2 至 3 步，记下中间状态。
 *    第 1 步：_______________________________________
 *    第 2 步：_______________________________________
 *    第 3 步：_______________________________________
 *
 * 5. 写代码前确定框架和边界，写完再记录复杂度。
 *    框架与边界用例：________________________________
 *    时间：__________________  空间：________________
 */
package linked;

import java.util.List;

public class P0146 {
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

class LRUCache {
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
