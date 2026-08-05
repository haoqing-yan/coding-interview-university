// ===== 数据结构和算法 TypeScript 实现模板 =====
// 这个文件包含基础数据结构的 TypeScript 实现框架

// ===== 1. 动态数组 (Dynamic Array) =====
class DynamicArray<T> {
    private arr: T[] = [];
    private capacity: number = 16;
    private size: number = 0;

    constructor() {
        this.arr = new Array(this.capacity);
    }

    push(value: T): void {
        if (this.size === this.capacity) {
            this.resize(this.capacity * 2);
        }
        this.arr[this.size++] = value;
    }

    pop(): T | null {
        if (this.size === 0) return null;
        const value = this.arr[--this.size];
        if (this.size > 0 && this.size === this.capacity / 4) {
            this.resize(this.capacity / 2);
        }
        return value;
    }

    at(index: number): T {
        if (index < 0 || index >= this.size) {
            throw new Error("Index out of bounds");
        }
        return this.arr[index];
    }

    private resize(newCapacity: number): void {
        const newArr = new Array(newCapacity);
        for (let i = 0; i < this.size; i++) {
            newArr[i] = this.arr[i];
        }
        this.arr = newArr;
        this.capacity = newCapacity;
    }

    getSize(): number { return this.size; }
    getCapacity(): number { return this.capacity; }

    toString(): string {
        const result: T[] = [];
        for (let i = 0; i < this.size; i++) {
            result.push(this.arr[i]);
        }
        return `[${result.join(", ")}]`;
    }
}

// ===== 2. 链表 (Singly Linked List) =====
class ListNode<T> {
    constructor(
        public value: T,
        public next: ListNode<T> | null = null
    ) {}
}

class LinkedList<T> {
    private head: ListNode<T> | null = null;
    private tail: ListNode<T> | null = null;
    private size: number = 0;

    pushFront(value: T): void {
        const newNode = new ListNode(value);
        if (!this.head) {
            this.head = this.tail = newNode;
        } else {
            newNode.next = this.head;
            this.head = newNode;
        }
        this.size++;
    }

    pushBack(value: T): void {
        const newNode = new ListNode(value);
        if (!this.head) {
            this.head = this.tail = newNode;
        } else {
            this.tail!.next = newNode;
            this.tail = newNode;
        }
        this.size++;
    }

    popFront(): T | null {
        if (!this.head) return null;
        const value = this.head.value;
        this.head = this.head.next;
        if (!this.head) this.tail = null;
        this.size--;
        return value;
    }

    popBack(): T | null {
        if (!this.head) return null;
        if (this.head === this.tail) {
            const value = this.head.value;
            this.head = this.tail = null;
            this.size--;
            return value;
        }

        let current = this.head;
        while (current.next !== this.tail) {
            current = current.next!;
        }
        const value = this.tail!.value;
        current.next = null;
        this.tail = current;
        this.size--;
        return value;
    }

    reverse(): void {
        let prev: ListNode<T> | null = null;
        let current = this.head;

        while (current) {
            const nextTemp = current.next;
            current.next = prev;
            prev = current;
            current = nextTemp;
        }

        [this.head, this.tail] = [this.tail, this.head];
    }

    toString(): string {
        const result: T[] = [];
        let current = this.head;
        while (current) {
            result.push(current.value);
            current = current.next;
        }
        return result.join(" -> ");
    }
}

// ===== 3. 栈 (Stack) =====
class Stack<T> {
    private items: T[] = [];

    push(item: T): void {
        this.items.push(item);
    }

    pop(): T | undefined {
        return this.items.pop();
    }

    peek(): T | undefined {
        return this.items[this.items.length - 1];
    }

    isEmpty(): boolean {
        return this.items.length === 0;
    }

    size(): number {
        return this.items.length;
    }
}

// 应用：检查括号是否匹配
class BalancedParentheses {
    static isValid(s: string): boolean {
        const stack = new Stack<string>();
        const pairs: { [key: string]: string } = {
            ')': '(',
            '}': '{',
            ']': '['
        };

        for (const char of s) {
            if (Object.values(pairs).includes(char)) {  // 左括号
                stack.push(char);
            } else if (char in pairs) {  // 右括号
                const left = stack.pop();
                if (!left || left !== pairs[char]) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}

// ===== 4. 队列 (Queue) =====
class Queue<T> {
    private items: T[] = [];

    enqueue(item: T): void {
        this.items.push(item);
    }

    dequeue(): T | undefined {
        return this.items.shift();
    }

    isEmpty(): boolean {
        return this.items.length === 0;
    }

    size(): number {
        return this.items.length;
    }
}

// ===== 5. 哈希表 (Hash Table) =====
class HashTable<K, V> {
    private table: Map<K, V> = new Map();

    put(key: K, value: V): void {
        this.table.set(key, value);
    }

    get(key: K): V | undefined {
        return this.table.get(key);
    }

    remove(key: K): boolean {
        return this.table.delete(key);
    }

    has(key: K): boolean {
        return this.table.has(key);
    }
}

// ===== 6. 二叉树和树遍历 =====
class TreeNode<T> {
    constructor(
        public value: T,
        public left: TreeNode<T> | null = null,
        public right: TreeNode<T> | null = null
    ) {}
}

class BinaryTree<T> {
    constructor(private root: TreeNode<T> | null) {}

    // 前序遍历：根 -> 左 -> 右
    preorder(node: TreeNode<T> | null): T[] {
        const result: T[] = [];
        if (!node) return result;

        result.push(node.value);
        result.push(...this.preorder(node.left));
        result.push(...this.preorder(node.right));
        return result;
    }

    // 中序遍历：左 -> 根 -> 右
    inorder(node: TreeNode<T> | null): T[] {
        const result: T[] = [];
        if (!node) return result;

        result.push(...this.inorder(node.left));
        result.push(node.value);
        result.push(...this.inorder(node.right));
        return result;
    }

    // 后序遍历：左 -> 右 -> 根
    postorder(node: TreeNode<T> | null): T[] {
        const result: T[] = [];
        if (!node) return result;

        result.push(...this.postorder(node.left));
        result.push(...this.postorder(node.right));
        result.push(node.value);
        return result;
    }

    // 层序遍历 (BFS)
    levelOrder(): T[][] {
        const result: T[][] = [];
        if (!this.root) return result;

        const queue: TreeNode<T>[] = [this.root];

        while (queue.length > 0) {
            const levelSize = queue.length;
            const currentLevel: T[] = [];

            for (let i = 0; i < levelSize; i++) {
                const node = queue.shift();
                if (node) {
                    currentLevel.push(node.value);
                    if (node.left) queue.push(node.left);
                    if (node.right) queue.push(node.right);
                }
            }
            result.push(currentLevel);
        }
        return result;
    }
}

// ===== 7. 二分查找 =====
class BinarySearch {
    static search(nums: number[], target: number): number {
        let left = 0, right = nums.length - 1;

        while (left <= right) {
            const mid = left + Math.floor((right - left) / 2);
            if (nums[mid] === target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
}

// ===== 8. 排序算法 =====
class Sorting {
    // 快速排序
    static quickSort(arr: number[]): void {
        if (arr.length === 0) return;
        this.quickSortHelper(arr, 0, arr.length - 1);
    }

    private static quickSortHelper(arr: number[], low: number, high: number): void {
        if (low < high) {
            const pi = this.partition(arr, low, high);
            this.quickSortHelper(arr, low, pi - 1);
            this.quickSortHelper(arr, pi + 1, high);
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

    // 归并排序
    static mergeSort(arr: number[]): void {
        if (arr.length === 0) return;
        this.mergeSortHelper(arr, 0, arr.length - 1);
    }

    private static mergeSortHelper(arr: number[], left: number, right: number): void {
        if (left < right) {
            const mid = left + Math.floor((right - left) / 2);
            this.mergeSortHelper(arr, left, mid);
            this.mergeSortHelper(arr, mid + 1, right);
            this.merge(arr, left, mid, right);
        }
    }

    private static merge(arr: number[], left: number, mid: number, right: number): void {
        const temp: number[] = [];
        let i = left, j = mid + 1;

        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp.push(arr[i++]);
            } else {
                temp.push(arr[j++]);
            }
        }

        while (i <= mid) temp.push(arr[i++]);
        while (j <= right) temp.push(arr[j++]);

        for (let k = 0; k < temp.length; k++) {
            arr[left + k] = temp[k];
        }
    }
}

// ===== 9. 图的表示和遍历 =====
class Graph {
    private adjacencyList: Map<number, number[]> = new Map();

    addEdge(u: number, v: number): void {
        if (!this.adjacencyList.has(u)) {
            this.adjacencyList.set(u, []);
        }
        if (!this.adjacencyList.has(v)) {
            this.adjacencyList.set(v, []);
        }
        this.adjacencyList.get(u)!.push(v);
        this.adjacencyList.get(v)!.push(u);  // 无向图
    }

    // 广度优先搜索 (BFS)
    bfs(start: number): number[] {
        const result: number[] = [];
        const visited = new Set<number>();
        const queue: number[] = [];

        queue.push(start);
        visited.add(start);

        while (queue.length > 0) {
            const node = queue.shift()!;
            result.push(node);

            const neighbors = this.adjacencyList.get(node) || [];
            for (const neighbor of neighbors) {
                if (!visited.has(neighbor)) {
                    visited.add(neighbor);
                    queue.push(neighbor);
                }
            }
        }
        return result;
    }

    // 深度优先搜索 (DFS)
    dfs(start: number): number[] {
        const result: number[] = [];
        const visited = new Set<number>();
        this.dfsHelper(start, visited, result);
        return result;
    }

    private dfsHelper(node: number, visited: Set<number>, result: number[]): void {
        visited.add(node);
        result.push(node);

        const neighbors = this.adjacencyList.get(node) || [];
        for (const neighbor of neighbors) {
            if (!visited.has(neighbor)) {
                this.dfsHelper(neighbor, visited, result);
            }
        }
    }
}

// ===== 测试 =====
function main() {
    // 测试动态数组
    console.log("=== 动态数组 ===");
    const da = new DynamicArray<number>();
    for (let i = 0; i < 5; i++) {
        da.push(i);
    }
    console.log(da.toString());  // [0, 1, 2, 3, 4]
    console.log("Pop:", da.pop());  // 4

    // 测试链表
    console.log("\n=== 链表 ===");
    const ll = new LinkedList<number>();
    ll.pushBack(1);
    ll.pushBack(2);
    ll.pushBack(3);
    console.log(ll.toString());  // 1 -> 2 -> 3
    ll.reverse();
    console.log("Reversed:", ll.toString());  // 3 -> 2 -> 1

    // 测试栈
    console.log("\n=== 栈 ===");
    const test = "()[]{}";
    console.log("Valid:", BalancedParentheses.isValid(test));

    // 测试二分查找
    console.log("\n=== 二分查找 ===");
    const arr = [1, 3, 5, 7, 9, 11, 13];
    console.log("Index of 7:", BinarySearch.search(arr, 7));  // 3
    console.log("Index of 6:", BinarySearch.search(arr, 6));  // -1

    // 测试排序
    console.log("\n=== 排序 ===");
    const unsorted = [3, 1, 4, 1, 5, 9, 2, 6];
    Sorting.quickSort(unsorted);
    console.log("Quick Sort:", unsorted);

    // 测试图
    console.log("\n=== 图遍历 ===");
    const graph = new Graph();
    const edges = [[0, 1], [0, 2], [1, 3], [2, 3], [3, 4]];
    for (const [u, v] of edges) {
        graph.addEdge(u, v);
    }
    console.log("BFS:", graph.bfs(0));
    console.log("DFS:", graph.dfs(0));
}

// 运行测试
main();

// 导出类供外部使用
export {
    DynamicArray,
    LinkedList,
    ListNode,
    Stack,
    Queue,
    HashTable,
    TreeNode,
    BinaryTree,
    Graph,
    BinarySearch,
    Sorting,
    BalancedParentheses
};

