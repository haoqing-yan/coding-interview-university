# README 学习详细指南（Java & TypeScript 版本）

## 📘 第一阶段：基础准备

### 1.1 理解项目目的

**这个项目是什么？**
- 作者通过 8-12 个月的自学获得了 Amazon 的 offer
- 这个计划包含了成为大公司软件工程师需要知道的 75% 内容
- 重点在 **算法、数据结构、系统设计**，不是前端或全栈开发

**为什么需要学习这些？**
- 大公司（FAANG）的技术面试会考这些内容
- 即使不去大公司，这些知识也对职业发展很重要
- 这些是计算机科学的核心基础

### 1.2 选择编程语言环境

**本学习计划推荐：**

| 语言 | 优点 | 缺点 | 推荐指数 |
|-----|------|------|---------|
| **Java** | 类型安全、业界常用、面试标准、资源丰富 | 代码较冗长 | ⭐⭐⭐⭐⭐ |
| **TypeScript** | 现代语言、易学、类型检查、Web 友好 | 面试时较少用 | ⭐⭐⭐⭐ |

**建议使用方式：**
- 主要用 Java 学习和做题（更符合大公司面试）
- 用 TypeScript 加强理解（通过重新实现）
- 两种语言交替使用可以深化理解

### 1.3 开发环境设置

**Java 环境：**
```bash
# 安装 Java 开发包
brew install openjdk@17

# 验证安装
java -version
javac -version

# 推荐 IDE：IntelliJ IDEA Community Edition
```

**TypeScript 环境：**
```bash
# 安装 Node.js 和 npm
brew install node

# 全局安装 TypeScript
npm install -g typescript

# 验证安装
tsc --version

# 推荐编辑器：VS Code + TypeScript 插件
```

---

## 📘 第二阶段详细：数据结构基础

### 2.1 Big-O 符号简明指南

**复杂度排序（从快到慢）：**
```
O(1) < O(log n) < O(n) < O(n log n) < O(n²) < O(n³) < O(2ⁿ) < O(n!)
常数   对数      线性   线性对数    平方    立方    指数    阶乘
```

**Java 中的时间复杂度示例：**
```java
// O(1) - 常数时间
int value = array[5];
map.get(key);

// O(n) - 线性时间
for (int i = 0; i < array.length; i++) { }

// O(n log n) - 线性对数
Arrays.sort(array);  // 使用归并或快速排序

// O(n²) - 平方时间
for (int i = 0; i < array.length; i++) {
    for (int j = 0; j < array.length; j++) { }
}
```

**TypeScript 中的时间复杂度示例：**
```typescript
// O(1) - 常数时间
const value = array[5];
map.get(key);

// O(n) - 线性时间
array.forEach(item => { });

// O(n log n) - 线性对数
array.sort((a, b) => a - b);

// O(n²) - 平方时间
for (let i = 0; i < array.length; i++) {
    for (let j = 0; j < array.length; j++) { }
}
```

### 2.2 数据结构学习路径

#### Java 实现要点

**数组 (Array)**
```java
// Java 中，int[] 是固定大小的
// ArrayList<Integer> 是动态大小的
List<Integer> list = new ArrayList<>();
list.add(1);       // O(1) amortized
list.get(0);       // O(1)
list.remove(0);    // O(n)
```

**链表 (LinkedList)**
```java
// Java 内置 LinkedList
LinkedList<Integer> list = new LinkedList<>();
list.addFirst(1);      // O(1)
list.addLast(2);       // O(1)
list.removeFirst();    // O(1)
list.get(0);          // O(n)
```

**栈 (Stack)**
```java
// Java 内置 Stack (推荐用 Deque)
Stack<Integer> stack = new Stack<>();
stack.push(1);
stack.pop();
stack.peek();

// 或用 Deque
Deque<Integer> stack = new ArrayDeque<>();
stack.push(1);
stack.pop();
```

**队列 (Queue)**
```java
// Java 内置 Queue (推荐用 Deque)
Queue<Integer> queue = new LinkedList<>();
queue.offer(1);    // 入队
queue.poll();      // 出队
queue.peek();      // 查看队头
```

**哈希表 (Hash Table)**
```java
// Java 内置 HashMap
Map<String, Integer> map = new HashMap<>();
map.put("key", 1);
map.get("key");        // 返回 1
map.getOrDefault("key", 0);
```

#### TypeScript 实现要点

**数组 (Array)**
```typescript
// TypeScript 数组是动态的
const arr: number[] = [];
arr.push(1);       // O(1) amortized
arr[0];            // O(1)
arr.splice(0, 1);  // O(n)
```

**Map (Hash Table)**
```typescript
// TypeScript Map
const map = new Map<string, number>();
map.set("key", 1);
map.get("key");        // 返回 1
map.has("key");        // true
map.delete("key");
```

**Set (集合)**
```typescript
// TypeScript Set
const set = new Set<number>();
set.add(1);
set.has(1);           // true
set.delete(1);
set.clear();
```

---

## 📘 第三阶段：核心算法

### 3.1 二分查找 (Binary Search)

**Java 实现：**
```java
public class BinarySearch {
    public static int search(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }
}
```

**TypeScript 实现：**
```typescript
class BinarySearch {
    static search(arr: number[], target: number): number {
        let left = 0, right = arr.length - 1;
        while (left <= right) {
            const mid = left + Math.floor((right - left) / 2);
            if (arr[mid] === target) return mid;
            else if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }
}
```

**关键点：**
- 数组必须已排序
- 使用 `mid = left + (right - left) / 2` 防止整数溢出
- 注意左右边界的处理

---

## 📘 第四阶段：树结构

### 4.1 树的遍历

**Java 递归实现：**
```java
class TreeNode {
    int val;
    TreeNode left, right;
}

// 前序遍历
void preorder(TreeNode node) {
    if (node == null) return;
    System.out.println(node.val);
    preorder(node.left);
    preorder(node.right);
}

// 迭代实现
void preorderIterative(TreeNode root) {
    if (root == null) return;
    Stack<TreeNode> stack = new Stack<>();
    stack.push(root);
    while (!stack.isEmpty()) {
        TreeNode node = stack.pop();
        System.out.println(node.val);
        if (node.right != null) stack.push(node.right);
        if (node.left != null) stack.push(node.left);
    }
}
```

**TypeScript 实现：**
```typescript
class TreeNode {
    val: number;
    left: TreeNode | null;
    right: TreeNode | null;
}

// 前序遍历（递归）
function preorder(node: TreeNode | null): number[] {
    if (!node) return [];
    return [node.val, ...preorder(node.left), ...preorder(node.right)];
}

// 层序遍历（BFS）
function levelOrder(root: TreeNode | null): number[][] {
    const result: number[][] = [];
    if (!root) return result;
    
    const queue: TreeNode[] = [root];
    while (queue.length > 0) {
        const level: number[] = [];
        const size = queue.length;
        for (let i = 0; i < size; i++) {
            const node = queue.shift()!;
            level.push(node.val);
            if (node.left) queue.push(node.left);
            if (node.right) queue.push(node.right);
        }
        result.push(level);
    }
    return result;
}
```

---

## 📘 第五阶段：排序算法

### 5.1 排序算法实现

**快速排序对比：**

Java 版本：
```java
public class QuickSort {
    public static void sort(int[] arr) {
        if (arr == null || arr.length == 0) return;
        sort(arr, 0, arr.length - 1);
    }
    
    private static void sort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            sort(arr, low, pi - 1);
            sort(arr, pi + 1, high);
        }
    }
    
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }
}
```

TypeScript 版本：
```typescript
class QuickSort {
    static sort(arr: number[]): void {
        if (arr.length === 0) return;
        this.sortHelper(arr, 0, arr.length - 1);
    }
    
    private static sortHelper(arr: number[], low: number, high: number): void {
        if (low < high) {
            const pi = this.partition(arr, low, high);
            this.sortHelper(arr, low, pi - 1);
            this.sortHelper(arr, pi + 1, high);
        }
    }
    
    private static partition(arr: number[], low: number, high: number): number {
        const pivot = arr[high];
        let i = low - 1;
        for (let j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                [arr[i], arr[j]] = [arr[j], arr[i]];
            }
        }
        [arr[i + 1], arr[high]] = [arr[high], arr[i + 1]];
        return i + 1;
    }
}
```

---

## 📘 第六阶段：图论

### 6.1 图的遍历

**Java BFS 实现：**
```java
public class Graph {
    private Map<Integer, List<Integer>> adjacencyList;
    
    public List<Integer> bfs(int start) {
        List<Integer> result = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        
        queue.offer(start);
        visited.add(start);
        
        while (!queue.isEmpty()) {
            int node = queue.poll();
            result.add(node);
            
            for (int neighbor : adjacencyList.get(node)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.offer(neighbor);
                }
            }
        }
        return result;
    }
}
```

**TypeScript DFS 实现：**
```typescript
class Graph {
    private adjacencyList: Map<number, number[]>;
    
    dfs(start: number): number[] {
        const result: number[] = [];
        const visited = new Set<number>();
        this.dfsHelper(start, visited, result);
        return result;
    }
    
    private dfsHelper(node: number, visited: Set<number>, result: number[]): void {
        visited.add(node);
        result.push(node);
        
        for (const neighbor of this.adjacencyList.get(node) || []) {
            if (!visited.has(neighbor)) {
                this.dfsHelper(neighbor, visited, result);
            }
        }
    }
}
```

---

## 💡 常见的坑和最佳实践

### Java 特有问题

❌ **常见错误：**
- 使用 `new Integer()` 而不是 `Integer.valueOf()`
- 忘记初始化 ArrayList 或 HashMap
- 整数溢出问题

✅ **最佳实践：**
```java
// 使用正确的类型
Map<String, Integer> map = new HashMap<>();
List<Integer> list = new ArrayList<>();

// 避免整数溢出
int mid = left + (right - left) / 2;  // 好
// int mid = (left + right) / 2;  // 坏

// 使用 for-each 循环
for (int num : array) { }
```

### TypeScript 特有问题

❌ **常见错误：**
- 忘记指定类型注解
- 使用 `any` 类型太频繁
- null/undefined 检查不周

✅ **最佳实践：**
```typescript
// 始终指定类型
function search(arr: number[], target: number): number {
    // ...
}

// 使用非空断言
const item = queue.shift()!;

// 显式处理 null/undefined
if (arr && arr.length > 0) {
    // ...
}
```

---

## 📚 LeetCode 做题建议

### Java 做题技巧

```java
// 题目模板：
class Solution {
    public <返回类型> methodName(<参数>) {
        // 1. 输入验证
        if (input == null || input.length == 0) {
            return defaultValue;
        }
        
        // 2. 初始化数据结构
        Map<String, Integer> map = new HashMap<>();
        List<Integer> result = new ArrayList<>();
        
        // 3. 核心逻辑
        for (int num : input) {
            // 处理逻辑
        }
        
        // 4. 返回结果
        return result;
    }
}
```

### TypeScript 做题技巧

```typescript
// 题目模板：
function methodName(input: Type[]): ReturnType {
    // 1. 输入验证
    if (!input || input.length === 0) {
        return defaultValue;
    }
    
    // 2. 初始化数据结构
    const map = new Map<string, number>();
    const result: number[] = [];
    
    // 3. 核心逻辑
    for (const item of input) {
        // 处理逻辑
    }
    
    // 4. 返回结果
    return result;
}
```

---

**最后更新**: 2026-08-04

