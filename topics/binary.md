# 二分

写循环前先确定答案所在区间、哪一侧能被排除，以及等号属于哪一侧。

[返回目录](../README.md)

<a name="p0035"></a>
## 35. 搜索插入位置 · 简单

- **识别线索**　升序数组中查值或应插入的位置。
- **解题思路**　在半开区间内找第一个大于等于目标的下标。中点太小就排除左段，否则保留中点作为可能边界。
- **时间复杂度**　O(log n)
- **额外空间复杂度**　O(1)

```text
输入  nums = [1, 3, 5, 6], target = 2
输出  1
```

[Java 题解与 main](../src/binary/p0035/Solution.java) · [力扣题目](https://leetcode.cn/problems/search-insert-position/)

<a name="p0074"></a>
## 74. 搜索二维矩阵 · 中等

- **识别线索**　每行有序且后一行首值大于前一行末值。
- **解题思路**　把整张表看成虚拟升序数组，索引除以列数得行、取余得列，再做普通二分。
- **时间复杂度**　O(log(m·n))
- **额外空间复杂度**　O(1)

```text
输入  matrix = [[1, 3, 5, 7], [10, 11, 16, 20], [23, 30, 34, 60]], target = 3
输出  true
```

[Java 题解与 main](../src/binary/p0074/Solution.java) · [力扣题目](https://leetcode.cn/problems/search-a-2d-matrix/)

<a name="p0034"></a>
## 34. 在排序数组中查找元素的第一个和最后一个位置 · 中等

- **识别线索**　有序数组允许重复，需要给出目标值的首末下标。
- **解题思路**　做两次边界二分，分别找首个 ≥ target 和首个 > target。先确认左边界确实命中，再把右边界减 1。
- **时间复杂度**　O(log n)
- **额外空间复杂度**　O(1)

```text
输入  nums = [5, 7, 7, 8, 8, 10], target = 8
输出  [3, 4]
```

[Java 题解与 main](../src/binary/p0034/Solution.java) · [力扣题目](https://leetcode.cn/problems/find-first-and-last-position-of-element-in-sorted-array/)

<a name="p0033"></a>
## 33. 搜索旋转排序数组 · 中等

- **识别线索**　互异的升序数组被旋转，仍要求对数时间找目标。
- **解题思路**　每次中点把区间分为两部分，至少一半仍有序。若目标落在有序半区中就在该半区继续，否则去另一半。
- **时间复杂度**　O(log n)
- **额外空间复杂度**　O(1)

```text
输入  nums = [4, 5, 6, 7, 0, 1, 2], target = 0
输出  4
```

[Java 题解与 main](../src/binary/p0033/Solution.java) · [力扣题目](https://leetcode.cn/problems/search-in-rotated-sorted-array/)

<a name="p0153"></a>
## 153. 寻找旋转排序数组中的最小值 · 中等

- **识别线索**　互异升序数组旋转后找最小值。
- **解题思路**　对比中点与右端。中点大则旋转点在其右边，否则最小值位于含中点的左半区。循环不断缩小候选。
- **时间复杂度**　O(log n)
- **额外空间复杂度**　O(1)

```text
输入  nums = [3, 4, 5, 1, 2]
输出  1
```

[Java 题解与 main](../src/binary/p0153/Solution.java) · [力扣题目](https://leetcode.cn/problems/find-minimum-in-rotated-sorted-array/)

<a name="p0004"></a>
## 4. 寻找两个正序数组的中位数 · 困难

- **识别线索**　两个有序数组求中位数，要求对数时间。
- **解题思路**　在较短数组上二分切点，另一数组的切点由左侧所需元素数决定。两个左端最大值都不超过对方右端最小值时，边界即可给出中位数。
- **时间复杂度**　O(log(min(m,n)+1))
- **额外空间复杂度**　O(1)，最多一层交换参数的递归

```text
输入  nums1 = [1, 2], nums2 = [3, 4]
输出  2.5
```

[Java 题解与 main](../src/binary/p0004/Solution.java) · [力扣题目](https://leetcode.cn/problems/median-of-two-sorted-arrays/)
