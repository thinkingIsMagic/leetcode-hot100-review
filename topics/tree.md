# 二叉树

先确定遍历顺序和每个节点需要返回的信息。树高 h 与最大层宽 w 对应不同的空间成本。

[返回目录](../README.md)

<a name="p0094"></a>
## 94. 二叉树的中序遍历 · 简单

- **识别线索**　要求按左子树、根、右子树的次序访问。
- **解题思路**　用栈暂存一路向左经过的祖先。没有左节点时弹出栈顶访问，再转到其右子树。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(h)，h 为树高

```text
输入  root = [1, null, 2, 3]
输出  [1, 3, 2]
```

[Java 题解与 main](../src/tree/p0094/Solution.java) · [力扣题目](https://leetcode.cn/problems/binary-tree-inorder-traversal/)

<a name="p0104"></a>
## 104. 二叉树的最大深度 · 简单

- **识别线索**　求根到最远叶子的节点数。
- **解题思路**　按层做 BFS，每次只处理当前已有的一批节点，并把孩子排到下一层。处理完的层数即最大深度。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(w)，w 为最大层宽

```text
输入  root = [3, 9, 20, null, null, 15, 7]
输出  3
```

[Java 题解与 main](../src/tree/p0104/Solution.java) · [力扣题目](https://leetcode.cn/problems/maximum-depth-of-binary-tree/)

<a name="p0226"></a>
## 226. 翻转二叉树 · 简单

- **识别线索**　要求翻转树，使每个节点的左右孩子对调。
- **解题思路**　后序递归翻转原左右子树，再把两个递归结果交换挂回当前节点。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(h)，递归栈

```text
输入  root = [4, 2, 7, 1, 3, 6, 9]
输出  [4, 7, 2, 9, 6, 3, 1]
```

[Java 题解与 main](../src/tree/p0226/Solution.java) · [力扣题目](https://leetcode.cn/problems/invert-binary-tree/)

<a name="p0101"></a>
## 101. 对称二叉树 · 简单

- **识别线索**　判断整棵树是否绕根左右镜像，空结构也要对应。
- **解题思路**　同时比较两侧节点。值相同后检查外侧一对、内侧一对，任一对形状或值不匹配就返回 false。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(h)，递归栈

```text
输入  root = [1, 2, 2, 3, 4, 4, 3]
输出  true
```

[Java 题解与 main](../src/tree/p0101/Solution.java) · [力扣题目](https://leetcode.cn/problems/symmetric-tree/)

<a name="p0543"></a>
## 543. 二叉树的直径 · 简单

- **识别线索**　求任意两个节点之间最长路径，答案按边计。
- **解题思路**　迭代后序，先得左右子树高度，再算穿过当前节点的路径长。用左右高度和更新直径，仅把较高分支加 1 传给父节点。
- **时间复杂度**　O(n) 期望
- **额外空间复杂度**　O(n)，后序节点栈与高度表

```text
输入  root = [1, 2, 3, 4, 5]
输出  3
```

[Java 题解与 main](../src/tree/p0543/Solution.java) · [力扣题目](https://leetcode.cn/problems/diameter-of-binary-tree/)

<a name="p0102"></a>
## 102. 二叉树的层序遍历 · 中等

- **识别线索**　要求按从上到下的层分组，层内从左到右。
- **解题思路**　将根入队，每轮先固定本层节点数。按左、右顺序把孩子入队，避免混入本层结果。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(w)，w 为最大层宽

```text
输入  root = [3, 9, 20, null, null, 15, 7]
输出  [[3], [9, 20], [15, 7]]
```

[Java 题解与 main](../src/tree/p0102/Solution.java) · [力扣题目](https://leetcode.cn/problems/binary-tree-level-order-traversal/)

<a name="p0108"></a>
## 108. 将有序数组转换为二叉搜索树 · 简单

- **识别线索**　升序数组要建成高度平衡的搜索树。
- **解题思路**　选区间中点为根，左右半区递归构造。每次把元素数分得尽可能均匀，保证平衡。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(log n)，递归栈

```text
输入  nums = [-10, -3, 0, 5, 9]
输出  [0, -3, 9, -10, null, 5]
```

[Java 题解与 main](../src/tree/p0108/Solution.java) · [力扣题目](https://leetcode.cn/problems/convert-sorted-array-to-binary-search-tree/)

<a name="p0098"></a>
## 98. 验证二叉搜索树 · 中等

- **识别线索**　验证严格 BST，所有后代都要满足祖先的顺序约束。
- **解题思路**　迭代中序，检查每个访问值都严格大于上一个。用 long 的最小值初始化，允许首个节点为 Integer.MIN_VALUE。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(h)

```text
输入  root = [5, 1, 4, null, null, 3, 6]
输出  false
```

[Java 题解与 main](../src/tree/p0098/Solution.java) · [力扣题目](https://leetcode.cn/problems/validate-binary-search-tree/)

<a name="p0230"></a>
## 230. 二叉搜索树中第 K 小的元素 · 中等

- **识别线索**　在 BST 中求第 k 小值，k 从 1 开始。
- **解题思路**　中序按升序访问。每弹出一个节点就减少剩余名次，第 k 个节点可立即返回。
- **时间复杂度**　O(h+k)
- **额外空间复杂度**　O(h)

```text
输入  root = [3, 1, 4, null, 2], k = 1
输出  1
```

[Java 题解与 main](../src/tree/p0230/Solution.java) · [力扣题目](https://leetcode.cn/problems/kth-smallest-element-in-a-bst/)

<a name="p0199"></a>
## 199. 二叉树的右视图 · 中等

- **识别线索**　从右侧看，每层只能看到最靠右的节点。
- **解题思路**　左孩子先入队，右孩子后入队。逐层 BFS，记录每层最后一个出队的值。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(w)，w 为最大层宽

```text
输入  root = [1, 2, 3, null, 5, null, 4]
输出  [1, 3, 4]
```

[Java 题解与 main](../src/tree/p0199/Solution.java) · [力扣题目](https://leetcode.cn/problems/binary-tree-right-side-view/)

<a name="p0114"></a>
## 114. 二叉树展开为链表 · 中等

- **识别线索**　原地展开树，顺序等同先序遍历，所有左指针为空。
- **解题思路**　若有左子树，把原右子树接到左子树的最右节点，再把左子树搬到右边。每次沿右链推进到先序中的下一个节点。
- **时间复杂度**　O(n)，寻找接点时每条边至多额外经过一次
- **额外空间复杂度**　O(1)

```text
输入  root = [1, 2, 5, 3, 4, null, 6]
输出  [1, null, 2, null, 3, null, 4, null, 5, null, 6]
```

[Java 题解与 main](../src/tree/p0114/Solution.java) · [力扣题目](https://leetcode.cn/problems/flatten-binary-tree-to-linked-list/)

<a name="p0105"></a>
## 105. 从前序与中序遍历序列构造二叉树 · 中等

- **识别线索**　已知前序和中序，节点值唯一，需要还原树。
- **解题思路**　前序区间首项是根。用中序下标查出左子树大小，据此划分两个遍历序列并递归重建。
- **时间复杂度**　O(n) 期望
- **额外空间复杂度**　O(n) 位置表加 O(h) 递归栈

```text
输入  preorder = [3, 9, 20, 15, 7], inorder = [9, 3, 15, 20, 7]
输出  [3, 9, 20, null, null, 15, 7]
```

[Java 题解与 main](../src/tree/p0105/Solution.java) · [力扣题目](https://leetcode.cn/problems/construct-binary-tree-from-preorder-and-inorder-traversal/)

<a name="p0437"></a>
## 437. 路径总和 III · 中等

- **识别线索**　路径可从任意节点开始，但只能往子节点走，允许负值。
- **解题思路**　DFS 维护根到当前节点的 long 前缀和。查当前和减目标值的历史次数，离开节点时撤销本节点的计数，避免跨分支配对。
- **时间复杂度**　O(n) 期望
- **额外空间复杂度**　O(h)，递归栈和当前路径的前缀表

```text
输入  root = [10, 5, -3, 3, 2, null, 11, 3, -2, null, 1], targetSum = 8
输出  3
```

[Java 题解与 main](../src/tree/p0437/Solution.java) · [力扣题目](https://leetcode.cn/problems/path-sum-iii/)

<a name="p0236"></a>
## 236. 二叉树的最近公共祖先 · 中等

- **识别线索**　普通二叉树找两个节点的最低公共祖先，祖先可以是节点本身。
- **解题思路**　迭代遍历记录父节点，直到 p、q 都出现。将 p 到根的节点放进集合，再从 q 向上找到第一个命中者。
- **时间复杂度**　O(n) 期望
- **额外空间复杂度**　O(n)

```text
输入  root = [3, 5, 1, 6, 2, 0, 8], p = 5, q = 1
输出  3
```

[Java 题解与 main](../src/tree/p0236/Solution.java) · [力扣题目](https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-tree/)

<a name="p0124"></a>
## 124. 二叉树中的最大路径和 · 困难

- **识别线索**　求任意非空连接路径的最大权值，路径可在某节点由左右两侧汇合。
- **解题思路**　后序计算每个节点向上可贡献的单边收益，忽略负收益。用左右收益加本节点更新全局最优，再只向父节点返回收益较高的一边。
- **时间复杂度**　O(n) 期望
- **额外空间复杂度**　O(n)，后序节点栈与收益表

```text
输入  root = [-10, 9, 20, null, null, 15, 7]
输出  42
```

[Java 题解与 main](../src/tree/p0124/Solution.java) · [力扣题目](https://leetcode.cn/problems/binary-tree-maximum-path-sum/)
