// ===== 数据结构和算法 Java 实现模板 =====
// 这个文件包含基础数据结构的 Java 实现框架

import java.util.*;

// ===== 1. 动态数组 (Dynamic Array / ArrayList) =====
class DynamicArray<T> {
    private Object[] arr;
    private int size;
    private int capacity;

    public DynamicArray() {
        this.capacity = 16;
        this.size = 0;
        this.arr = new Object[capacity];
    }

    public void push(T value) {
        if (size == capacity) {
            resize(capacity * 2);
        }
        arr[size++] = value;
    }

    public T pop() {
        if (size == 0) return null;
        @SuppressWarnings("unchecked")
        T value = (T) arr[--size];
        if (size > 0 && size == capacity / 4) {
            resize(capacity / 2);
        }
        return value;
    }

    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        @SuppressWarnings("unchecked")
        T value = (T) arr[index];
        return value;
    }

    private void resize(int newCapacity) {
        Object[] newArr = new Object[newCapacity];
        System.arraycopy(arr, 0, newArr, 0, size);
        arr = newArr;
        capacity = newCapacity;
    }

    public int size() { return size; }
    public int capacity() { return capacity; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(arr[i]);
            if (i < size - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}

// ===== 2. 链表 (Singly Linked List) =====
class ListNode<T> {
    T value;
    ListNode<T> next;

    public ListNode(T value) {
        this.value = value;
        this.next = null;
    }
}

class LinkedList<T> {
    private ListNode<T> head;
    private ListNode<T> tail;
    private int size;

    public LinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void pushFront(T value) {
        ListNode<T> newNode = new ListNode<>(value);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        size++;
    }

    public void pushBack(T value) {
        ListNode<T> newNode = new ListNode<>(value);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public T popFront() {
        if (head == null) return null;
        T value = head.value;
        head = head.next;
        if (head == null) tail = null;
        size--;
        return value;
    }

    public T popBack() {
        if (head == null) return null;
        if (head == tail) {
            T value = head.value;
            head = tail = null;
            size--;
            return value;
        }

        ListNode<T> current = head;
        while (current.next != tail) {
            current = current.next;
        }
        T value = tail.value;
        current.next = null;
        tail = current;
        size--;
        return value;
    }

    public void reverse() {
        ListNode<T> prev = null;
        ListNode<T> current = head;
        while (current != null) {
            ListNode<T> nextTemp = current.next;
            current.next = prev;
            prev = current;
            current = nextTemp;
        }
        ListNode<T> tempNode = head;
        head = tail;
        tail = tempNode;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        ListNode<T> current = head;
        while (current != null) {
            sb.append(current.value);
            if (current.next != null) sb.append(" -> ");
            current = current.next;
        }
        return sb.toString();
    }
}

// ===== 3. 栈 (Stack) =====
class Stack<T> {
    private List<T> items;

    public Stack() {
        this.items = new ArrayList<>();
    }

    public void push(T item) {
        items.add(item);
    }

    public T pop() {
        if (isEmpty()) return null;
        return items.remove(items.size() - 1);
    }

    public T peek() {
        if (isEmpty()) return null;
        return items.get(items.size() - 1);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int size() {
        return items.size();
    }
}

// 应用：检查括号是否匹配
class BalancedParentheses {
    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        Map<Character, Character> pairs = new HashMap<>();
        pairs.put(')', '(');
        pairs.put('}', '{');
        pairs.put(']', '[');

        for (char c : s.toCharArray()) {
            if (pairs.containsValue(c)) {  // 左括号
                stack.push(c);
            } else if (pairs.containsKey(c)) {  // 右括号
                if (stack.isEmpty() || !stack.pop().equals(pairs.get(c))) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}

// ===== 4. 队列 (Queue) =====
class Queue<T> {
    private Deque<T> items;

    public Queue() {
        this.items = new LinkedList<>();
    }

    public void enqueue(T item) {
        items.addLast(item);
    }

    public T dequeue() {
        if (isEmpty()) return null;
        return items.removeFirst();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int size() {
        return items.size();
    }
}

// ===== 5. 哈希表 (Hash Table) =====
class HashTable<K, V> {
    private static final int INITIAL_SIZE = 10;
    private List<Map.Entry<K, V>>[] table;
    private int size;

    @SuppressWarnings("unchecked")
    public HashTable() {
        this.table = new List[INITIAL_SIZE];
        for (int i = 0; i < INITIAL_SIZE; i++) {
            table[i] = new ArrayList<>();
        }
        this.size = 0;
    }

    private int hash(K key) {
        return Math.abs(key.hashCode()) % table.length;
    }

    public void put(K key, V value) {
        int index = hash(key);
        List<Map.Entry<K, V>> bucket = table[index];

        for (int i = 0; i < bucket.size(); i++) {
            if (bucket.get(i).getKey().equals(key)) {
                bucket.set(i, new AbstractMap.SimpleEntry<>(key, value));
                return;
            }
        }
        bucket.add(new AbstractMap.SimpleEntry<>(key, value));
        size++;
    }

    public V get(K key) {
        int index = hash(key);
        List<Map.Entry<K, V>> bucket = table[index];

        for (Map.Entry<K, V> entry : bucket) {
            if (entry.getKey().equals(key)) {
                return entry.getValue();
            }
        }
        return null;
    }

    public boolean remove(K key) {
        int index = hash(key);
        List<Map.Entry<K, V>> bucket = table[index];

        for (int i = 0; i < bucket.size(); i++) {
            if (bucket.get(i).getKey().equals(key)) {
                bucket.remove(i);
                size--;
                return true;
            }
        }
        return false;
    }
}

// ===== 6. 二叉树和树遍历 =====
class TreeNode<T> {
    T value;
    TreeNode<T> left;
    TreeNode<T> right;

    public TreeNode(T value) {
        this.value = value;
        this.left = null;
        this.right = null;
    }
}

class BinaryTree<T> {
    private TreeNode<T> root;

    public BinaryTree(TreeNode<T> root) {
        this.root = root;
    }

    // 前序遍历：根 -> 左 -> 右
    public List<T> preorder(TreeNode<T> node) {
        List<T> result = new ArrayList<>();
        if (node == null) return result;

        result.add(node.value);
        result.addAll(preorder(node.left));
        result.addAll(preorder(node.right));
        return result;
    }

    // 中序遍历：左 -> 根 -> 右
    public List<T> inorder(TreeNode<T> node) {
        List<T> result = new ArrayList<>();
        if (node == null) return result;

        result.addAll(inorder(node.left));
        result.add(node.value);
        result.addAll(inorder(node.right));
        return result;
    }

    // 后序遍历：左 -> 右 -> 根
    public List<T> postorder(TreeNode<T> node) {
        List<T> result = new ArrayList<>();
        if (node == null) return result;

        result.addAll(postorder(node.left));
        result.addAll(postorder(node.right));
        result.add(node.value);
        return result;
    }

    // 层序遍历 (BFS)
    public List<List<T>> levelOrder() {
        List<List<T>> result = new ArrayList<>();
        if (root == null) return result;

        Queue<TreeNode<T>> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<T> currentLevel = new ArrayList<>();

            for (int i = 0; i < levelSize; i++) {
                TreeNode<T> node = queue.poll();
                currentLevel.add(node.value);

                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            result.add(currentLevel);
        }
        return result;
    }
}

// ===== 7. 二分查找 =====
class BinarySearch {
    public static int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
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
    public static void quickSort(int[] arr) {
        if (arr == null || arr.length == 0) return;
        quickSort(arr, 0, arr.length - 1);
    }

    private static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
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

    // 归并排序
    public static void mergeSort(int[] arr) {
        if (arr == null || arr.length == 0) return;
        mergeSort(arr, 0, arr.length - 1);
    }

    private static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= mid) temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];

        System.arraycopy(temp, 0, arr, left, temp.length);
    }
}

// ===== 9. 图的表示和遍历 =====
class Graph {
    private Map<Integer, List<Integer>> adjacencyList;

    public Graph() {
        this.adjacencyList = new HashMap<>();
    }

    public void addEdge(int u, int v) {
        adjacencyList.putIfAbsent(u, new ArrayList<>());
        adjacencyList.putIfAbsent(v, new ArrayList<>());
        adjacencyList.get(u).add(v);
        adjacencyList.get(v).add(u);  // 无向图
    }

    // 广度优先搜索 (BFS)
    public List<Integer> bfs(int start) {
        List<Integer> result = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            result.add(node);

            for (int neighbor : adjacencyList.getOrDefault(node, new ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.offer(neighbor);
                }
            }
        }
        return result;
    }

    // 深度优先搜索 (DFS)
    public List<Integer> dfs(int start) {
        List<Integer> result = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        dfsHelper(start, visited, result);
        return result;
    }

    private void dfsHelper(int node, Set<Integer> visited, List<Integer> result) {
        visited.add(node);
        result.add(node);

        for (int neighbor : adjacencyList.getOrDefault(node, new ArrayList<>())) {
            if (!visited.contains(neighbor)) {
                dfsHelper(neighbor, visited, result);
            }
        }
    }
}

// ===== 测试 =====
public class DataStructuresTemplate {
    public static void main(String[] args) {
        // 测试动态数组
        System.out.println("=== 动态数组 ===");
        DynamicArray<Integer> da = new DynamicArray<>();
        for (int i = 0; i < 5; i++) {
            da.push(i);
        }
        System.out.println(da);  // [0, 1, 2, 3, 4]
        System.out.println("Pop: " + da.pop());  // 4

        // 测试链表
        System.out.println("\n=== 链表 ===");
        LinkedList<Integer> ll = new LinkedList<>();
        ll.pushBack(1);
        ll.pushBack(2);
        ll.pushBack(3);
        System.out.println(ll);  // 1 -> 2 -> 3
        ll.reverse();
        System.out.println("Reversed: " + ll);  // 3 -> 2 -> 1

        // 测试栈
        System.out.println("\n=== 栈 ===");
        Stack<Character> stack = new Stack<>();
        String test = "()[]{}";
        System.out.println("Valid: " + BalancedParentheses.isValid(test));

        // 测试二分查找
        System.out.println("\n=== 二分查找 ===");
        int[] arr = {1, 3, 5, 7, 9, 11, 13};
        System.out.println("Index of 7: " + BinarySearch.search(arr, 7));  // 3
        System.out.println("Index of 6: " + BinarySearch.search(arr, 6));  // -1

        // 测试排序
        System.out.println("\n=== 排序 ===");
        int[] unsorted = {3, 1, 4, 1, 5, 9, 2, 6};
        Sorting.quickSort(unsorted);
        System.out.println("Quick Sort: " + Arrays.toString(unsorted));

        // 测试图
        System.out.println("\n=== 图遍历 ===");
        Graph graph = new Graph();
        int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {2, 3}, {3, 4}};
        for (int[] edge : edges) {
            graph.addEdge(edge[0], edge[1]);
        }
        System.out.println("BFS: " + graph.bfs(0));
        System.out.println("DFS: " + graph.dfs(0));
    }
}

