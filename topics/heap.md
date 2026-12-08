# 堆与队列

Top K 可维护堆顶阈值或按频次分桶。流式中位数需要同时维护两半的排序边界。

[返回目录](../README.md)

<a name="p0215"></a>
## 215. 数组中的第K个最大元素 · 中等

- **识别线索**　找未排序数组中第 k 大，重复值也占名次。
- **解题思路**　维护大小至多 k 的小顶堆，堆满后仅用更大的元素替换堆顶。最终堆顶就是前 k 大中的最小者。
- **时间复杂度**　O(n log(k+1))
- **额外空间复杂度**　O(k)

```text
输入  nums = [3, 2, 3, 1, 2, 4, 5, 5, 6], k = 4
输出  4
```

[Java 题解与 main](../src/heap/p0215/Solution.java) · [力扣题目](https://leetcode.cn/problems/kth-largest-element-in-an-array/)

<a name="p0347"></a>
## 347. 前 K 个高频元素 · 中等

- **识别线索**　选出现频率最高的 k 个值，结果可任意顺序。
- **解题思路**　哈希计数后，按频率把不同值放到 1 至 n 号桶。倒序扫描桶，只取前 k 个值，时间满足题目的优于排序要求。
- **时间复杂度**　O(n) 期望
- **额外空间复杂度**　O(n)

```text
输入  nums = [1, 1, 1, 2, 2, 3], k = 2
输出  [1, 2]
```

[Java 题解与 main](../src/heap/p0347/Solution.java) · [力扣题目](https://leetcode.cn/problems/top-k-frequent-elements/)

<a name="p0295"></a>
## 295. 数据流的中位数 · 困难

- **识别线索**　数据流持续插入，任意时刻都可能查询中位数。
- **解题思路**　左半放大顶堆、右半放小顶堆。插入后转移堆顶，使左侧与右侧一样大或多一个。中位数只由堆顶决定。
- **时间复杂度**　addNum O(log n)，findMedian O(1)
- **额外空间复杂度**　O(n)

```text
输入  addNum(1), addNum(2), findMedian(), addNum(3), findMedian()
输出  [1.5, 2.0]
```

[Java 题解与 main](../src/heap/p0295/MedianFinder.java) · [力扣题目](https://leetcode.cn/problems/find-median-from-data-stream/)
