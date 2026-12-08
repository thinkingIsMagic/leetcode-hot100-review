# 链表

先画出会变动的 next 指针，明确要保留的后继、区间前驱和新头。

[返回目录](../README.md)

<a name="p0160"></a>
## 160. 相交链表 · 简单

- **识别线索**　两条无环链表可能在同一个节点汇合，按节点身份判断。
- **解题思路**　两个指针走完各自链表后切换到对方头部。这样两边都走过两条链表的长度差，最终在交点或 null 相遇。
- **时间复杂度**　O(m+n)
- **额外空间复杂度**　O(1)

```text
输入  A = [4, 1] + common, B = [5, 6, 1] + common, common = [8, 4, 5]
输出  8
```

[Java 题解与 main](../src/linked/p0160/Solution.java) · [力扣题目](https://leetcode.cn/problems/intersection-of-two-linked-lists/)

<a name="p0206"></a>
## 206. 反转链表 · 简单

- **识别线索**　单链表要反转指针方向，返回新头。
- **解题思路**　逐节点保存原后继，把当前 next 指向前驱，再推进前驱和当前指针。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  head = [1, 2, 3, 4, 5]
输出  [5, 4, 3, 2, 1]
```

[Java 题解与 main](../src/linked/p0206/Solution.java) · [力扣题目](https://leetcode.cn/problems/reverse-linked-list/)

<a name="p0234"></a>
## 234. 回文链表 · 简单

- **识别线索**　判断单链表是否回文，进阶要求常量额外空间。
- **解题思路**　快慢指针找前半段末尾，反转后半段后逐对比较。比较完再反转回去，使调用者的链表恢复原样。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  head = [1, 2, 2, 1]
输出  true
```

[Java 题解与 main](../src/linked/p0234/Solution.java) · [力扣题目](https://leetcode.cn/problems/palindrome-linked-list/)

<a name="p0141"></a>
## 141. 环形链表 · 简单

- **识别线索**　判断沿 next 走是否会重复访问同一节点。
- **解题思路**　慢指针每轮一步，快指针每轮两步。快指针到尾部则无环，否则在环上每轮缩短一步距离，必相遇。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  head = [3, 2, 0, -4], 尾节点指向下标 1
输出  true
```

[Java 题解与 main](../src/linked/p0141/Solution.java) · [力扣题目](https://leetcode.cn/problems/linked-list-cycle/)

<a name="p0142"></a>
## 142. 环形链表 II · 中等

- **识别线索**　除了判断环，还要返回入环的节点。
- **解题思路**　快慢指针相遇后，将慢指针重置为头。头到入口的距离与相遇点沿环到入口的距离模环长相同，两指针等速步进会在入口相遇。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  head = [3, 2, 0, -4], 尾节点指向下标 1
输出  2
```

[Java 题解与 main](../src/linked/p0142/Solution.java) · [力扣题目](https://leetcode.cn/problems/linked-list-cycle-ii/)

<a name="p0021"></a>
## 21. 合并两个有序链表 · 简单

- **识别线索**　两条链表各自有序，要求合并成一条。
- **解题思路**　用哑节点统一处理头部，尾指针每次接上两个头中较小者。一条用尽后直接接另一条剩余部分。
- **时间复杂度**　O(m+n)
- **额外空间复杂度**　O(1)

```text
输入  list1 = [1, 2, 4], list2 = [1, 3, 4]
输出  [1, 1, 2, 3, 4, 4]
```

[Java 题解与 main](../src/linked/p0021/Solution.java) · [力扣题目](https://leetcode.cn/problems/merge-two-sorted-lists/)

<a name="p0002"></a>
## 2. 两数相加 · 中等

- **识别线索**　链表按个位到高位存储两数，需要逐位相加。
- **解题思路**　两条链按位扫描，缺位补 0。每个和对 10 取余作为本位，整除 10 为进位，最后可能多出一位。
- **时间复杂度**　O(max(m,n))
- **额外空间复杂度**　O(1)

```text
输入  l1 = [9, 9], l2 = [1]
输出  [0, 0, 1]
```

[Java 题解与 main](../src/linked/p0002/Solution.java) · [力扣题目](https://leetcode.cn/problems/add-two-numbers/)

<a name="p0019"></a>
## 19. 删除链表的倒数第 N 个结点 · 中等

- **识别线索**　单趟删除倒数第 n 个节点，可能要删掉头。
- **解题思路**　快慢指针从哑节点起步，快指针先走 n 步。再同速走到快指针在尾部，慢指针恰好在待删节点前。
- **时间复杂度**　O(L)，L 为链表长度
- **额外空间复杂度**　O(1)

```text
输入  head = [1, 2, 3, 4, 5], n = 2
输出  [1, 2, 3, 5]
```

[Java 题解与 main](../src/linked/p0019/Solution.java) · [力扣题目](https://leetcode.cn/problems/remove-nth-node-from-end-of-list/)

<a name="p0024"></a>
## 24. 两两交换链表中的节点 · 中等

- **识别线索**　链表每两个相邻节点交换，奇数时末节点保留。
- **解题思路**　记录当前对的前驱，取出两节点后用三条 next 重连，再把前驱移到交换后的第二个节点。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  head = [1, 2, 3, 4, 5]
输出  [2, 1, 4, 3, 5]
```

[Java 题解与 main](../src/linked/p0024/Solution.java) · [力扣题目](https://leetcode.cn/problems/swap-nodes-in-pairs/)

<a name="p0025"></a>
## 25. K 个一组翻转链表 · 困难

- **识别线索**　每 k 个节点反转，最后一组不足 k 要保留。
- **解题思路**　每轮先找到本组第 k 个节点并保存后一组头。把后一组头当作反转初始前驱，翻转到组尾后把前一组接到新组头。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  head = [1, 2, 3, 4, 5], k = 3
输出  [3, 2, 1, 4, 5]
```

[Java 题解与 main](../src/linked/p0025/Solution.java) · [力扣题目](https://leetcode.cn/problems/reverse-nodes-in-k-group/)

<a name="p0138"></a>
## 138. 随机链表的复制 · 中等

- **识别线索**　链表节点还有随机指针，要求深拷贝并保留同一指向关系。
- **解题思路**　第一趟为每个旧节点创建副本并存映射，第二趟用映射填充新节点的 next 和 random。
- **时间复杂度**　O(n) 期望
- **额外空间复杂度**　O(n)

```text
输入  head = [[7, null], [13, 0], [11, 1]]，每对第二项为 random 下标
输出  [[7, null], [13, 0], [11, 1]]
```

[Java 题解与 main](../src/linked/p0138/Solution.java) · [力扣题目](https://leetcode.cn/problems/copy-list-with-random-pointer/)

<a name="p0146"></a>
## 146. LRU 缓存 · 中等

- **识别线索**　容量固定，按最近访问时间淘汰，get 和 put 需常数时间。
- **解题思路**　哈希表定位节点，双向链表维护顺序。访问或更新时移到头部，超容量时从尾部淘汰并删除映射。两端用哑节点简化重连。
- **时间复杂度**　get、put 期望 O(1)
- **额外空间复杂度**　O(capacity)

```text
输入  capacity = 2, put(1,1), put(2,2), get(1), put(3,3), get(2), get(3)
输出  [1, -1, 3]
```

[Java 题解与 main](../src/linked/p0146/LRUCache.java) · [力扣题目](https://leetcode.cn/problems/lru-cache/)
