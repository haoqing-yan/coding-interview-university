# LeetCode 题目速查和常见题型 (Java & TypeScript)

## 📊 推荐做题顺序

| 难度 | 数量 | 推荐时间 | 语言选择 |
|-----|------|--------|--------|
| Easy | 30-40 道 | 1-2 周 | Java 为主 |
| Medium | 60-80 道 | 4-6 周 | Java 为主 |
| Hard | 20-30 道 | 2-4 周 | 可选 |

---

## 🔖 数组题 (Array) - 必做 15 题

### Top Easy 题目

**1. Two Sum (LeetCode 1)**
- 题型：哈希表
- 时间：O(n)，空间：O(n)

Java 解法：
```java
class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[] {map.get(complement), i};
            }
            map.put(nums[i], i);
        }
        return new int[] {0, 0};
    }
}
```

TypeScript 解法：
```typescript
function twoSum(nums: number[], target: number): number[] {
    const map = new Map<number, number>();
    for (let i = 0; i < nums.length; i++) {
        const complement = target - nums[i];
        if (map.has(complement)) {
            return [map.get(complement)!, i];
        }
        map.set(nums[i], i);
    }
    return [0, 0];
}
```

**2. Best Time to Buy and Sell Stock (LeetCode 121)**
- 题型：贪心
- 时间：O(n)，空间：O(1)

Java 解法：
```java
class Solution {
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int price : prices) {
            minPrice = Math.min(minPrice, price);
            maxProfit = Math.max(maxProfit, price - minPrice);
        }
        return maxProfit;
    }
}
```

**3. Contain Duplicate (LeetCode 217)**
- 题型：集合
- 时间：O(n)，空间：O(n)

Java 解法：
```java
class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (seen.contains(num)) return true;
            seen.add(num);
        }
        return false;
    }
}
```

---

## 🔖 链表题 (Linked List) - 必做 10 题

### Top Easy 题目

**1. Reverse Linked List (LeetCode 206)**
- 题型：链表反转
- 时间：O(n)，空间：O(1)

Java 解法：
```java
class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }
        return prev;
    }
}
```

TypeScript 解法：
```typescript
function reverseList(head: ListNode | null): ListNode | null {
    let prev: ListNode | null = null;
    let curr = head;
    while (curr) {
        const next = curr.next;
        curr.next = prev;
        prev = curr;
        curr = next;
    }
    return prev;
}
```

**2. Merge Two Sorted Lists (LeetCode 21)**
- 题型：双指针
- 时间：O(n+m)，空间：O(1)

**3. Linked List Cycle (LeetCode 141)**
- 题型：快慢指针
- 时间：O(n)，空间：O(1)

---

## 🔖 栈和队列题 (Stack & Queue) - 必做 10 题

### Top Easy 题目

**1. Valid Parentheses (LeetCode 20)**
- 题型：栈
- 时间：O(n)，空间：O(n)

Java 解法：
```java
class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        Map<Character, Character> pairs = new HashMap<>();
        pairs.put(')', '(');
        pairs.put('}', '{');
        pairs.put(']', '[');
        
        for (char c : s.toCharArray()) {
            if (!pairs.containsKey(c)) {
                stack.push(c);
            } else {
                if (stack.isEmpty() || stack.pop() != pairs.get(c)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
```

**2. Min Stack (LeetCode 155)**
- 题型：栈的变种
- 时间：O(1)，空间：O(n)

---

## 🔖 树题 (Tree) - 必做 20 题

### Top Easy 题目

**1. Invert Binary Tree (LeetCode 226)**
- 题型：递归
- 时间：O(n)，空间：O(h)

Java 解法：
```java
class Solution {
    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null;
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;
        invertTree(root.left);
        invertTree(root.right);
        return root;
    }
}
```

**2. Maximum Depth of Binary Tree (LeetCode 104)**
- 题型：DFS
- 时间：O(n)，空间：O(h)

Java 解法：
```java
class Solution {
    public int maxDepth(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }
}
```

**3. Binary Tree Level Order Traversal (LeetCode 102)**
- 题型：BFS
- 时间：O(n)，空间：O(w)，w 是最宽层的宽度

Java 解法：
```java
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();
            
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                currentLevel.add(node.val);
                
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            result.add(currentLevel);
        }
        return result;
    }
}
```

**4. Validate Binary Search Tree (LeetCode 98)**
- 题型：BST 验证
- 时间：O(n)，空间：O(h)

Java 解法：
```java
class Solution {
    public boolean isValidBST(TreeNode root) {
        return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    
    private boolean isValid(TreeNode node, long min, long max) {
        if (node == null) return true;
        if (node.val <= min || node.val >= max) return false;
        return isValid(node.left, min, node.val) && 
               isValid(node.right, node.val, max);
    }
}
```

---

## 🔖 二分查找题 - 必做 8 题

### Top Easy 题目

**1. Binary Search (LeetCode 704)**
- 题型：标准二分查找
- 时间：O(log n)，空间：O(1)

**2. Search Insert Position (LeetCode 35)**
- 题型：二分查找变种
- 时间：O(log n)，空间：O(1)

---

## 🔖 动态规划题 - 必做 15 题

### Top Easy 题目

**1. Climbing Stairs (LeetCode 70)**
- 题型：一维 DP
- 时间：O(n)，空间：O(n)

Java 解法：
```java
class Solution {
    public int climbStairs(int n) {
        if (n <= 2) return n;
        int[] dp = new int[n + 1];
        dp[1] = 1;
        dp[2] = 2;
        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }
}
```

TypeScript 解法：
```typescript
function climbStairs(n: number): number {
    if (n <= 2) return n;
    const dp = new Array(n + 1);
    dp[1] = 1;
    dp[2] = 2;
    for (let i = 3; i <= n; i++) {
        dp[i] = dp[i - 1] + dp[i - 2];
    }
    return dp[n];
}
```

**2. House Robber (LeetCode 198)**
- 题型：一维 DP
- 时间：O(n)，空间：O(1)

**3. Maximum Subarray (LeetCode 53)**
- 题型：DP / Kadane 算法
- 时间：O(n)，空间：O(1)

---

## 🔖 图论题 - 必做 10 题

### Top Easy 题目

**1. Number of Islands (LeetCode 200)**
- 题型：DFS / BFS
- 时间：O(m*n)，空间：O(m*n)

Java 解法：
```java
class Solution {
    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    dfs(grid, i, j);
                    count++;
                }
            }
        }
        return count;
    }
    
    private void dfs(char[][] grid, int i, int j) {
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length 
            || grid[i][j] == '0') {
            return;
        }
        grid[i][j] = '0';
        dfs(grid, i + 1, j);
        dfs(grid, i - 1, j);
        dfs(grid, i, j + 1);
        dfs(grid, i, j - 1);
    }
}
```

---

## 💡 常用技巧总结

| 技巧 | 适用场景 | 代码框架 |
|-----|--------|--------|
| **双指针** | 数组、链表 | `left = 0, right = n-1` |
| **快慢指针** | 链表、环检测 | 检测环、找中点 |
| **滑动窗口** | 子数组、子字符串 | `while (right < n)` |
| **前缀和** | 区间求和 | `prefix[i] = prefix[i-1] + arr[i]` |
| **哈希表** | 计数、映射 | `Map<T, Integer> map` |
| **堆** | Top K、排序 | `PriorityQueue<Integer> pq` |
| **栈** | 括号、单调栈 | `Stack<T> stack` |
| **BFS** | 最短路径、分层 | `Queue<T> queue` |
| **DFS** | 全量搜索、路径 | 递归实现 |
| **DP** | 最优化 | `dp[i] = ...` |

---

## 📝 做题步骤

1. **理解问题**（2 分钟）
   - 输入输出
   - 限制条件
   - 示例

2. **分析例子**（3 分钟）
   - 用小例子验证理解

3. **设计算法**（5 分钟）
   - 暴力解法
   - 优化思路

4. **编写代码**（10 分钟）
   - 清晰的逻辑
   - 处理边界

5. **测试验证**（5 分钟）
   - 用例检查
   - 复杂度分析

---

**最后更新**: 2026-08-04

