# 数组与双指针

先看数据是否有序、是否要求原地修改，再判断用哈希、前缀量、写指针还是从两端收缩。

[返回目录](../README.md)

<a name="p0001"></a>
## 1. 两数之和 · 简单

- **识别线索**　无序数组找两项之和，要求返回原下标。
- **解题思路**　从左到右，用哈希表记录已扫过的值与下标。先查 target − x，再存 x，避免使用同一位置两次。
- **时间复杂度**　O(n) 期望
- **额外空间复杂度**　O(n)

```text
输入  nums = [2, 7, 11, 15], target = 9
输出  [0, 1]
```

[Java 题解与 main](../src/arrays/p0001/Solution.java) · [力扣题目](https://leetcode.cn/problems/two-sum/)

<a name="p0049"></a>
## 49. 字母异位词分组 · 中等

- **识别线索**　字符相同且每种字符出现次数相同的单词要分组。
- **解题思路**　排序后相同的单词共享同一个键，用哈希表归组。用 LinkedHashMap 保留组首次出现的顺序，方便核对示例。
- **时间复杂度**　O(n·k log k)，k 为最长单词长度
- **额外空间复杂度**　O(n·k)，用于保存键与分组索引

```text
输入  strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
输出  [[eat, tea, ate], [tan, nat], [bat]]
```

[Java 题解与 main](../src/arrays/p0049/Solution.java) · [力扣题目](https://leetcode.cn/problems/group-anagrams/)

<a name="p0128"></a>
## 128. 最长连续序列 · 中等

- **识别线索**　无序且允许重复，要求最长的连续整数值段和线性时间。
- **解题思路**　用集合去重。仅在 x−1 不存在时从 x 开始向右扩展。每一段只有一个起点，每个元素至多被扩展访问一次。
- **时间复杂度**　O(n) 期望
- **额外空间复杂度**　O(n)

```text
输入  nums = [100, 4, 200, 1, 3, 2, 2]
输出  4
```

[Java 题解与 main](../src/arrays/p0128/Solution.java) · [力扣题目](https://leetcode.cn/problems/longest-consecutive-sequence/)

<a name="p0283"></a>
## 283. 移动零 · 简单

- **识别线索**　原地把零移到末尾，同时保持非零元素相对顺序。
- **解题思路**　写指针指向下一个非零元素的落点。顺序抄写所有非零值，然后把剩余位置补零。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  nums = [0, 1, 0, 3, 12]
输出  [1, 3, 12, 0, 0]
```

[Java 题解与 main](../src/arrays/p0283/Solution.java) · [力扣题目](https://leetcode.cn/problems/move-zeroes/)

<a name="p0011"></a>
## 11. 盛最多水的容器 · 中等

- **识别线索**　两条线决定容积，高度取较矮一侧。
- **解题思路**　从最宽的两端开始。面积受矮侧限制，如果固定矮侧而缩短宽度，面积不会变大，因此淘汰当前矮侧。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  height = [1, 8, 6, 2, 5, 4, 8, 3, 7]
输出  49
```

[Java 题解与 main](../src/arrays/p0011/Solution.java) · [力扣题目](https://leetcode.cn/problems/container-with-most-water/)

<a name="p0015"></a>
## 15. 三数之和 · 中等

- **识别线索**　找所有和为零的三元组，结果按值去重。
- **解题思路**　排序后固定第一个数，在其右侧用相向双指针逼近目标。固定值和命中后两侧的相同值都要跳过。
- **时间复杂度**　O(n²)
- **额外空间复杂度**　O(n)，计入 JDK 排序可能使用的临时空间

```text
输入  nums = [-1, 0, 1, 2, -1, -4]
输出  [[-1, -1, 2], [-1, 0, 1]]
```

[Java 题解与 main](../src/arrays/p0015/Solution.java) · [力扣题目](https://leetcode.cn/problems/3sum/)

<a name="p0042"></a>
## 42. 接雨水 · 困难

- **识别线索**　每列积水由左右最高挡板中较低的一个决定。
- **解题思路**　从两端收缩，维护已扫描的左右最高值。若 leftMax ≤ rightMax，右侧已找到足够高的挡板，可以结算当前左指针，反之结算右指针。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  height = [4, 2, 0, 3, 2, 5]
输出  9
```

[Java 题解与 main](../src/arrays/p0042/Solution.java) · [力扣题目](https://leetcode.cn/problems/trapping-rain-water/)

<a name="p0560"></a>
## 560. 和为 K 的子数组 · 中等

- **识别线索**　统计和为 k 的连续子数组，元素可以为负。
- **解题思路**　维护前缀和频次。当前前缀为 sum 时，需要此前的 sum−k。先计数再登记当前前缀，并用频次 1 初始化空前缀 0。
- **时间复杂度**　O(n) 期望
- **额外空间复杂度**　O(n)

```text
输入  nums = [1, -1, 0], k = 0
输出  3
```

[Java 题解与 main](../src/arrays/p0560/Solution.java) · [力扣题目](https://leetcode.cn/problems/subarray-sum-equals-k/)

<a name="p0056"></a>
## 56. 合并区间 · 中等

- **识别线索**　合并交叠的闭区间，端点相接也算重叠。
- **解题思路**　先按左端点排序。顺扫时，若后一区间起点不超过当前末端则延长末端，否则输出当前区间并开启下一段。
- **时间复杂度**　O(n log n)
- **额外空间复杂度**　O(n)，Java 对引用数组排序的临时空间

```text
输入  intervals = [[1, 3], [2, 6], [8, 10], [15, 18]]
输出  [[1, 6], [8, 10], [15, 18]]
```

[Java 题解与 main](../src/arrays/p0056/Solution.java) · [力扣题目](https://leetcode.cn/problems/merge-intervals/)

<a name="p0189"></a>
## 189. 轮转数组 · 中等

- **识别线索**　原地把数组循环右移 k 步，k 可能超过长度。
- **解题思路**　先取 k 对长度的余数。先整体反转，再分别反转前 k 个元素和其余元素，恢复两个块各自的内部顺序。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  nums = [1, 2, 3, 4, 5, 6, 7], k = 3
输出  [5, 6, 7, 1, 2, 3, 4]
```

[Java 题解与 main](../src/arrays/p0189/Solution.java) · [力扣题目](https://leetcode.cn/problems/rotate-array/)

<a name="p0238"></a>
## 238. 除了自身以外数组的乘积 · 中等

- **识别线索**　每项取其余元素的乘积，禁用除法，数组可能含零。
- **解题思路**　第一趟把左侧前缀积写进答案，第二趟从右向左累计后缀积并乘到对应答案项上。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  nums = [-1, 1, 0, -3, 3]
输出  [0, 0, 9, 0, 0]
```

[Java 题解与 main](../src/arrays/p0238/Solution.java) · [力扣题目](https://leetcode.cn/problems/product-of-array-except-self/)

<a name="p0041"></a>
## 41. 缺失的第一个正数 · 困难

- **识别线索**　找最小缺失正数，要求线性时间和常数空间。
- **解题思路**　答案落在 1 到 n+1。把范围内的值 x 交换到 x−1，目标已有 x 时停止交换。第一个位置和值不匹配的位置就是答案。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  nums = [3, 4, -1, 1]
输出  2
```

[Java 题解与 main](../src/arrays/p0041/Solution.java) · [力扣题目](https://leetcode.cn/problems/first-missing-positive/)

<a name="p0073"></a>
## 73. 矩阵置零 · 中等

- **识别线索**　矩阵里的零要清整行整列，要求原地修改。
- **解题思路**　先记首行和首列自身是否含零，用两者的单元格给内部行列做标记。按标记清内部，最后处理首行首列。
- **时间复杂度**　O(m·n)
- **额外空间复杂度**　O(1)

```text
输入  matrix = [[1, 1, 1], [1, 0, 1], [1, 1, 1]]
输出  [[1, 0, 1], [0, 0, 0], [1, 0, 1]]
```

[Java 题解与 main](../src/arrays/p0073/Solution.java) · [力扣题目](https://leetcode.cn/problems/set-matrix-zeroes/)

<a name="p0054"></a>
## 54. 螺旋矩阵 · 中等

- **识别线索**　矩形矩阵顺时针从外圈向内输出。
- **解题思路**　保存上下左右四个边界。每扫完一条边就收缩边界，扫描下边和左边前判断对应方向是否还有元素。
- **时间复杂度**　O(m·n)
- **额外空间复杂度**　O(1)

```text
输入  matrix = [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
输出  [1, 2, 3, 6, 9, 8, 7, 4, 5]
```

[Java 题解与 main](../src/arrays/p0054/Solution.java) · [力扣题目](https://leetcode.cn/problems/spiral-matrix/)

<a name="p0048"></a>
## 48. 旋转图像 · 中等

- **识别线索**　正方形矩阵顺时针转 90°，必须原地完成。
- **解题思路**　先转置，把 (r,c) 移到 (c,r)。再逐行反转，把它移到 (c,n−1−r)，正好是顺时针的位置。
- **时间复杂度**　O(n²)
- **额外空间复杂度**　O(1)

```text
输入  matrix = [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
输出  [[7, 4, 1], [8, 5, 2], [9, 6, 3]]
```

[Java 题解与 main](../src/arrays/p0048/Solution.java) · [力扣题目](https://leetcode.cn/problems/rotate-image/)

<a name="p0240"></a>
## 240. 搜索二维矩阵 II · 中等

- **识别线索**　矩阵行和列分别有序，整行拼接后可能无序。
- **解题思路**　从右上角开始。当前值太大就排除当前列，太小就排除当前行，每步缩减搜索矩形。
- **时间复杂度**　O(m+n)
- **额外空间复杂度**　O(1)

```text
输入  matrix = [[1, 4, 7], [2, 5, 8], [3, 6, 9]], target = 6
输出  true
```

[Java 题解与 main](../src/arrays/p0240/Solution.java) · [力扣题目](https://leetcode.cn/problems/search-a-2d-matrix-ii/)

<a name="p0136"></a>
## 136. 只出现一次的数字 · 简单

- **识别线索**　除一个值只出现一次外，其他值都出现两次。
- **解题思路**　把所有元素异或。相同值抵消，结合律与交换律保证只剩单独出现的值。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  nums = [4, 1, 2, 1, 2]
输出  4
```

[Java 题解与 main](../src/arrays/p0136/Solution.java) · [力扣题目](https://leetcode.cn/problems/single-number/)

<a name="p0169"></a>
## 169. 多数元素 · 简单

- **识别线索**　保证有一个元素出现次数严格大于一半。
- **解题思路**　用候选与计数做配对抵消。相同值加票，异值减票，归零时换候选。删掉一对不同值不会消灭多数优势。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  nums = [2, 2, 1, 1, 1, 2, 2]
输出  2
```

[Java 题解与 main](../src/arrays/p0169/Solution.java) · [力扣题目](https://leetcode.cn/problems/majority-element/)

<a name="p0075"></a>
## 75. 颜色分类 · 中等

- **识别线索**　只有 0、1、2 三种值，要求一趟原地分类。
- **解题思路**　维护左边全 0、右边全 2、中间已扫描部分全 1 的边界。遇到 2 从右换回的值还没检查，因此当前指针停留。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  nums = [2, 0, 2, 1, 1, 0]
输出  [0, 0, 1, 1, 2, 2]
```

[Java 题解与 main](../src/arrays/p0075/Solution.java) · [力扣题目](https://leetcode.cn/problems/sort-colors/)

<a name="p0031"></a>
## 31. 下一个排列 · 中等

- **识别线索**　原地求字典序中刚好更大的排列，到末尾后回到最小排列。
- **解题思路**　从右找首个升序相邻对，其左端为枢轴。换入右边最小的更大值，再反转降序后缀使其最小。全降序时直接反转整个数组。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  nums = [1, 3, 2]
输出  [2, 1, 3]
```

[Java 题解与 main](../src/arrays/p0031/Solution.java) · [力扣题目](https://leetcode.cn/problems/next-permutation/)

<a name="p0287"></a>
## 287. 寻找重复数 · 中等

- **识别线索**　n+1 个数，值在 1 至 n，只一个值重复，输入不可修改。
- **解题思路**　把索引到值视为函数图。从索引 0 出发用 Floyd 快慢指针找环，再让一个指针回到 0 同速前进。相遇处有两条入边，对应重复值。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  nums = [1, 3, 4, 2, 2]
输出  2
```

[Java 题解与 main](../src/arrays/p0287/Solution.java) · [力扣题目](https://leetcode.cn/problems/find-the-duplicate-number/)
