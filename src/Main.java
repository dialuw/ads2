// Main.java - один файл со всем кодом

import java.util.LinkedList;

class TreeNode {
    int value;
    TreeNode left;
    TreeNode right;

    TreeNode(int value) {
        this.value = value;
        this.left = null;
        this.right = null;
    }
}

class BinaryTree {
    private TreeNode root;

    public BinaryTree() {
        this.root = null;
    }

    public void insert(int value) {
        root = insertRecursive(root, value);
        System.out.println("Вставлен элемент: " + value);
    }

    private TreeNode insertRecursive(TreeNode node, int value) {
        if (node == null) {
            return new TreeNode(value);
        }
        if (value < node.value) {
            node.left = insertRecursive(node.left, value);
        } else if (value > node.value) {
            node.right = insertRecursive(node.right, value);
        }
        return node;
    }

    public void delete(int value) {
        if (search(value)) {
            root = deleteRecursive(root, value);
            System.out.println("Удален элемент: " + value);
        } else {
            System.out.println("Элемент " + value + " не найден в дереве");
        }
    }

    private TreeNode deleteRecursive(TreeNode node, int value) {
        if (node == null) {
            return null;
        }
        if (value < node.value) {
            node.left = deleteRecursive(node.left, value);
        } else if (value > node.value) {
            node.right = deleteRecursive(node.right, value);
        } else {
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }
            node.value = findMinValue(node.right);
            node.right = deleteRecursive(node.right, node.value);
        }
        return node;
    }

    private int findMinValue(TreeNode node) {
        int minValue = node.value;
        while (node.left != null) {
            minValue = node.left.value;
            node = node.left;
        }
        return minValue;
    }

    public boolean search(int value) {
        return searchRecursive(root, value);
    }

    private boolean searchRecursive(TreeNode node, int value) {
        if (node == null) {
            return false;
        }
        if (node.value == value) {
            return true;
        }
        return value < node.value ? searchRecursive(node.left, value) : searchRecursive(node.right, value);
    }

    public void countEvenOdd() {
        int[] counts = countEvenOddRecursive(root);
        System.out.println("Четных элементов: " + counts[0]);
        System.out.println("Нечетных элементов: " + counts[1]);
    }

    private int[] countEvenOddRecursive(TreeNode node) {
        if (node == null) {
            return new int[]{0, 0};
        }
        int[] leftCounts = countEvenOddRecursive(node.left);
        int[] rightCounts = countEvenOddRecursive(node.right);
        int even = leftCounts[0] + rightCounts[0];
        int odd = leftCounts[1] + rightCounts[1];
        if (node.value % 2 == 0) {
            even++;
        } else {
            odd++;
        }
        return new int[]{even, odd};
    }

    public void findMinAndMax() {
        if (isEmpty()) {
            System.out.println("Дерево пустое, нет минимального и максимального элементов");
            return;
        }
        int min = findMin(root);
        int max = findMax(root);
        System.out.println("Минимальный элемент: " + min);
        System.out.println("Максимальный элемент: " + max);
    }

    private int findMin(TreeNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node.value;
    }

    private int findMax(TreeNode node) {
        while (node.right != null) {
            node = node.right;
        }
        return node.value;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public void deleteTree() {
        root = null;
        System.out.println("Дерево полностью удалено");
    }

    public int getHeight() {
        return calculateHeight(root);
    }

    private int calculateHeight(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int leftHeight = calculateHeight(node.left);
        int rightHeight = calculateHeight(node.right);
        return Math.max(leftHeight, rightHeight) + 1;
    }

    public void displayTree() {
        if (isEmpty()) {
            System.out.println("Дерево пустое");
            return;
        }
        System.out.println("\n=== Дерево (горизонтальное представление) ===");
        printTree(root, 0);
        System.out.println("\n=== Дерево (обход в порядке возрастания) ===");
        inorderTraversal(root);
        System.out.println();
    }

    private void printTree(TreeNode node, int level) {
        if (node == null) {
            return;
        }
        printTree(node.right, level + 1);
        for (int i = 0; i < level; i++) {
            System.out.print("    ");
        }
        System.out.println(node.value);
        printTree(node.left, level + 1);
    }

    private void inorderTraversal(TreeNode node) {
        if (node != null) {
            inorderTraversal(node.left);
            System.out.print(node.value + " ");
            inorderTraversal(node.right);
        }
    }

    public void printHeight() {
        System.out.println("Высота дерева: " + getHeight());
    }
}

class HashEntry {
    int key;
    int value;

    HashEntry(int key, int value) {
        this.key = key;
        this.value = value;
    }

    public String toString() {
        return "(" + key + "->" + value + ")";
    }
}

class HashTable {
    private LinkedList<HashEntry>[] table;
    private int size;
    private static final int DEFAULT_CAPACITY = 10;

    @SuppressWarnings("unchecked")
    public HashTable() {
        this.size = DEFAULT_CAPACITY;
        table = new LinkedList[size];
        for (int i = 0; i < size; i++) {
            table[i] = new LinkedList<>();
        }
    }

    @SuppressWarnings("unchecked")
    public HashTable(int capacity) {
        this.size = capacity;
        table = new LinkedList[size];
        for (int i = 0; i < size; i++) {
            table[i] = new LinkedList<>();
        }
    }

    private int hash(int key) {
        return key % size;
    }

    public void put(int key, int value) {
        int index = hash(key);
        LinkedList<HashEntry> bucket = table[index];
        for (HashEntry entry : bucket) {
            if (entry.key == key) {
                entry.value = value;
                System.out.println("Обновлен элемент: ключ=" + key + ", значение=" + value);
                return;
            }
        }
        bucket.add(new HashEntry(key, value));
        System.out.println("Добавлен элемент: ключ=" + key + ", значение=" + value);
    }

    public void remove(int key) {
        int index = hash(key);
        LinkedList<HashEntry> bucket = table[index];
        for (HashEntry entry : bucket) {
            if (entry.key == key) {
                bucket.remove(entry);
                System.out.println("Удален элемент: ключ=" + key);
                return;
            }
        }
        System.out.println("Элемент с ключом " + key + " не найден");
    }

    public Integer get(int key) {
        int index = hash(key);
        LinkedList<HashEntry> bucket = table[index];
        for (HashEntry entry : bucket) {
            if (entry.key == key) {
                return entry.value;
            }
        }
        return null;
    }

    public int sumOfValues() {
        int sum = 0;
        for (int i = 0; i < size; i++) {
            for (HashEntry entry : table[i]) {
                sum += entry.value;
            }
        }
        System.out.println("Сумма всех значений: " + sum);
        return sum;
    }

    public void findMaxAndMin() {
        if (isEmpty()) {
            System.out.println("Хеш-таблица пуста");
            return;
        }
        Integer maxKey = null;
        Integer minKey = null;
        Integer maxValue = null;
        Integer minValue = null;
        for (int i = 0; i < size; i++) {
            for (HashEntry entry : table[i]) {
                if (maxValue == null || entry.value > maxValue) {
                    maxValue = entry.value;
                    maxKey = entry.key;
                }
                if (minValue == null || entry.value < minValue) {
                    minValue = entry.value;
                    minKey = entry.key;
                }
            }
        }
        System.out.println("Максимальный элемент: ключ=" + maxKey + ", значение=" + maxValue);
        System.out.println("Минимальный элемент: ключ=" + minKey + ", значение=" + minValue);
    }

    public void printEvenAndOdd() {
        System.out.println("\nЧетные элементы (значение четное):");
        boolean hasEven = false;
        for (int i = 0; i < size; i++) {
            for (HashEntry entry : table[i]) {
                if (entry.value % 2 == 0) {
                    System.out.print("  " + entry);
                    hasEven = true;
                }
            }
        }
        if (!hasEven) {
            System.out.println("  Нет четных элементов");
        }
        System.out.println("\nНечетные элементы (значение нечетное):");
        boolean hasOdd = false;
        for (int i = 0; i < size; i++) {
            for (HashEntry entry : table[i]) {
                if (entry.value % 2 != 0) {
                    System.out.print("  " + entry);
                    hasOdd = true;
                }
            }
        }
        if (!hasOdd) {
            System.out.println("  Нет нечетных элементов");
        }
        System.out.println();
    }

    public boolean isEmpty() {
        for (int i = 0; i < size; i++) {
            if (!table[i].isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public void display() {
        System.out.println("\n=== ХЕШ-ТАБЛИЦА ===");
        if (isEmpty()) {
            System.out.println("Таблица пуста");
            return;
        }
        for (int i = 0; i < size; i++) {
            if (!table[i].isEmpty()) {
                System.out.print("Ячейка " + i + ": ");
                for (HashEntry entry : table[i]) {
                    System.out.print(entry + " ");
                }
                System.out.println();
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("========== БИНАРНОЕ ДЕРЕВО ==========\n");
        BinaryTree tree = new BinaryTree();

        System.out.println("--- ЗАДАНИЕ 1: Вставка элементов ---");
        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        tree.insert(60);
        tree.insert(80);
        tree.displayTree();

        System.out.println("\n--- ЗАДАНИЕ 2: Удаление элемента ---");
        tree.delete(20);
        tree.displayTree();
        tree.delete(50);
        tree.displayTree();

        System.out.println("\n--- ЗАДАНИЕ 3: Четные и нечетные элементы ---");
        tree.countEvenOdd();

        System.out.println("\n--- ЗАДАНИЕ 4: Минимум и Максимум ---");
        tree.findMinAndMax();

        System.out.println("\n--- ЗАДАНИЕ 5: Проверка на пустоту ---");
        System.out.println("Дерево пустое? " + tree.isEmpty());
        System.out.println("\n--- Удаление дерева ---");
        tree.deleteTree();
        System.out.println("Дерево пустое? " + tree.isEmpty());

        System.out.println("\n--- ЗАДАНИЕ 6: Высота дерева ---");
        BinaryTree tree2 = new BinaryTree();
        tree2.insert(10);
        tree2.insert(5);
        tree2.insert(15);
        tree2.insert(3);
        tree2.insert(7);
        tree2.insert(12);
        tree2.insert(18);
        tree2.insert(1);
        tree2.displayTree();
        tree2.printHeight();

        System.out.println("\n\n========== ХЕШ-ТАБЛИЦА ==========\n");
        HashTable hashTable = new HashTable();

        System.out.println("--- ЗАДАНИЕ 7: Добавление и удаление элементов ---");
        hashTable.put(1, 10);
        hashTable.put(2, 15);
        hashTable.put(11, 20);
        hashTable.put(3, 25);
        hashTable.put(4, 30);
        hashTable.display();

        hashTable.remove(2);
        hashTable.display();

        System.out.println("\n--- ЗАДАНИЕ 8: Сумма элементов ---");
        hashTable.sumOfValues();

        System.out.println("\n--- ЗАДАНИЕ 9: Максимум и минимум ---");
        hashTable.findMaxAndMin();

        System.out.println("\n--- ЗАДАНИЕ 10: Четные и нечетные элементы ---");
        hashTable.printEvenAndOdd();
    }
}