# LeetCode Hot 100 · Java 练习仓库

在 VS Code 打开整个仓库，从下面的索引选择题目。每题一个 `P题号.java`。题意、力扣原文链接和两行笔记在文件开头，往下就是待写方法。原文短摘、官方示例和本地 `main` 在方法之后。

[四周复习计划](PLAN.md) · [力扣官方题单](https://leetcode.cn/studyplan/top-100-liked/)

## 每道题怎么练

1. 打开力扣题干，自己写下输入、目标和关键约束。认出常见模式时，补一句题干里的什么条件让你想到它。
2. 一时想不到做法就写出暴力解，找出实际重复计算或不必要的搜索，再考虑拆子问题、复用已有结果、缩小范围或证明局部选择成立。
3. 手推 2 至 3 步，把中间状态写出来。先列实现框架，再填方法体，最后记录复杂度和容易漏的边界。

## 在 VS Code 运行

安装 **Extension Pack for Java**，本仓库使用 JDK 17。题目方法保留力扣签名，方法体留给你填写。写完后点 `main` 上方的 **Run**，也可以在仓库根目录直接运行源文件。

```sh
java src/arrays/P0001.java
```

`main` 里的本地示例可以按需修改。待填方法抛出的异常会提示你先完成题目方法。

提交时把普通题写好的方法和辅助方法粘到力扣的 `Solution` 类中。设计题把写好的构造器、方法和字段粘到力扣提供的同名类中。示例 `main` 和本地节点类型供本地练习使用。

## 题目索引

### 数组与双指针（21 题）

[1. 两数之和](src/arrays/P0001.java)、[49. 字母异位词分组](src/arrays/P0049.java)、[128. 最长连续序列](src/arrays/P0128.java)、[283. 移动零](src/arrays/P0283.java)、[11. 盛最多水的容器](src/arrays/P0011.java)、[15. 三数之和](src/arrays/P0015.java)、[42. 接雨水](src/arrays/P0042.java)、[560. 和为 K 的子数组](src/arrays/P0560.java)、[56. 合并区间](src/arrays/P0056.java)、[189. 轮转数组](src/arrays/P0189.java)、[238. 除了自身以外数组的乘积](src/arrays/P0238.java)、[41. 缺失的第一个正数](src/arrays/P0041.java)、[73. 矩阵置零](src/arrays/P0073.java)、[54. 螺旋矩阵](src/arrays/P0054.java)、[48. 旋转图像](src/arrays/P0048.java)、[240. 搜索二维矩阵 II](src/arrays/P0240.java)、[136. 只出现一次的数字](src/arrays/P0136.java)、[169. 多数元素](src/arrays/P0169.java)、[75. 颜色分类](src/arrays/P0075.java)、[31. 下一个排列](src/arrays/P0031.java)、[287. 寻找重复数](src/arrays/P0287.java)

### 滑动窗口（4 题）

[3. 无重复字符的最长子串](src/window/P0003.java)、[438. 找到字符串中所有字母异位词](src/window/P0438.java)、[239. 滑动窗口最大值](src/window/P0239.java)、[76. 最小覆盖子串](src/window/P0076.java)

### 栈（5 题）

[20. 有效的括号](src/stack/P0020.java)、[155. 最小栈](src/stack/P0155.java)、[394. 字符串解码](src/stack/P0394.java)、[739. 每日温度](src/stack/P0739.java)、[84. 柱状图中最大的矩形](src/stack/P0084.java)

### 链表（12 题）

[160. 相交链表](src/linked/P0160.java)、[206. 反转链表](src/linked/P0206.java)、[234. 回文链表](src/linked/P0234.java)、[141. 环形链表](src/linked/P0141.java)、[142. 环形链表 II](src/linked/P0142.java)、[21. 合并两个有序链表](src/linked/P0021.java)、[2. 两数相加](src/linked/P0002.java)、[19. 删除链表的倒数第 N 个结点](src/linked/P0019.java)、[24. 两两交换链表中的节点](src/linked/P0024.java)、[25. K 个一组翻转链表](src/linked/P0025.java)、[138. 随机链表的复制](src/linked/P0138.java)、[146. LRU 缓存](src/linked/P0146.java)

### 二叉树（15 题）

[94. 二叉树的中序遍历](src/tree/P0094.java)、[104. 二叉树的最大深度](src/tree/P0104.java)、[226. 翻转二叉树](src/tree/P0226.java)、[101. 对称二叉树](src/tree/P0101.java)、[543. 二叉树的直径](src/tree/P0543.java)、[102. 二叉树的层序遍历](src/tree/P0102.java)、[108. 将有序数组转换为二叉搜索树](src/tree/P0108.java)、[98. 验证二叉搜索树](src/tree/P0098.java)、[230. 二叉搜索树中第 K 小的元素](src/tree/P0230.java)、[199. 二叉树的右视图](src/tree/P0199.java)、[114. 二叉树展开为链表](src/tree/P0114.java)、[105. 从前序与中序遍历序列构造二叉树](src/tree/P0105.java)、[437. 路径总和 III](src/tree/P0437.java)、[236. 二叉树的最近公共祖先](src/tree/P0236.java)、[124. 二叉树中的最大路径和](src/tree/P0124.java)

### 图（4 题）

[200. 岛屿数量](src/graph/P0200.java)、[994. 腐烂的橘子](src/graph/P0994.java)、[207. 课程表](src/graph/P0207.java)、[208. 实现 Trie (前缀树)](src/graph/P0208.java)

### 回溯（8 题）

[46. 全排列](src/backtrack/P0046.java)、[78. 子集](src/backtrack/P0078.java)、[17. 电话号码的字母组合](src/backtrack/P0017.java)、[39. 组合总和](src/backtrack/P0039.java)、[22. 括号生成](src/backtrack/P0022.java)、[79. 单词搜索](src/backtrack/P0079.java)、[131. 分割回文串](src/backtrack/P0131.java)、[51. N 皇后](src/backtrack/P0051.java)

### 二分（6 题）

[35. 搜索插入位置](src/binary/P0035.java)、[74. 搜索二维矩阵](src/binary/P0074.java)、[34. 在排序数组中查找元素的第一个和最后一个位置](src/binary/P0034.java)、[33. 搜索旋转排序数组](src/binary/P0033.java)、[153. 寻找旋转排序数组中的最小值](src/binary/P0153.java)、[4. 寻找两个正序数组的中位数](src/binary/P0004.java)

### 堆与队列（3 题）

[215. 数组中的第K个最大元素](src/heap/P0215.java)、[347. 前 K 个高频元素](src/heap/P0347.java)、[295. 数据流的中位数](src/heap/P0295.java)

### 动态规划（16 题）

[53. 最大子数组和](src/dp/P0053.java)、[70. 爬楼梯](src/dp/P0070.java)、[118. 杨辉三角](src/dp/P0118.java)、[198. 打家劫舍](src/dp/P0198.java)、[279. 完全平方数](src/dp/P0279.java)、[322. 零钱兑换](src/dp/P0322.java)、[139. 单词拆分](src/dp/P0139.java)、[300. 最长递增子序列](src/dp/P0300.java)、[152. 乘积最大子数组](src/dp/P0152.java)、[416. 分割等和子集](src/dp/P0416.java)、[32. 最长有效括号](src/dp/P0032.java)、[62. 不同路径](src/dp/P0062.java)、[64. 最小路径和](src/dp/P0064.java)、[5. 最长回文子串](src/dp/P0005.java)、[1143. 最长公共子序列](src/dp/P1143.java)、[72. 编辑距离](src/dp/P0072.java)

### 贪心（4 题）

[121. 买卖股票的最佳时机](src/greedy/P0121.java)、[55. 跳跃游戏](src/greedy/P0055.java)、[45. 跳跃游戏 II](src/greedy/P0045.java)、[763. 划分字母区间](src/greedy/P0763.java)

### 分治（2 题）

[148. 排序链表](src/divide/P0148.java)、[23. 合并 K 个升序链表](src/divide/P0023.java)
