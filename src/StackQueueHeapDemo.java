import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Arrays;

class DynamicStack {
    private ArrayList<Double> stack;

    public DynamicStack() {
        stack = new ArrayList<>();
    }

    public void push(double value) {
        stack.add(value);
    }

    public double pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty! Cannot pop.");
        }
        return stack.remove(stack.size() - 1);
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.print("Stack (top -> bottom): ");
        for (int i = stack.size() - 1; i >= 0; i--) {
            System.out.print(stack.get(i) + " ");
        }
        System.out.println();
    }

    public void clear() {
        stack.clear();
        System.out.println("Stack cleared");
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }

    public ArrayList<Double> getElements() {
        return new ArrayList<>(stack);
    }

    public void setElements(ArrayList<Double> newElements) {
        this.stack = newElements;
    }

    public int size() {
        return stack.size();
    }
}

class DynamicQueue {
    private LinkedList<Double> queue;

    public DynamicQueue() {
        queue = new LinkedList<>();
    }

    public void enqueue(double value) {
        queue.add(value);
    }

    public double dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty! Cannot dequeue.");
        }
        return queue.removeFirst();
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.print("Queue (front -> rear): ");
        for (double value : queue) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    public void clear() {
        queue.clear();
        System.out.println("Queue cleared");
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public LinkedList<Double> getElements() {
        return new LinkedList<>(queue);
    }

    public void setElements(LinkedList<Double> newElements) {
        this.queue = newElements;
    }
}

class HeapUtils {
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void heapify(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        if (largest != i) {
            swap(arr, i, largest);
            heapify(arr, n, largest);
        }
    }

    public static void buildHeap(int[] arr) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
    }
}

public class StackQueueHeapDemo {
    public static void main(String[] args) {
        System.out.println("========== TASKS 1 AND 2: STACK ==========\n");

        DynamicStack stack = new DynamicStack();

        System.out.println("1. Adding elements to stack: 5.5, 2.3, 8.1, 3.7, 10.2");
        stack.push(5.5);
        stack.push(2.3);
        stack.push(8.1);
        stack.push(3.7);
        stack.push(10.2);

        System.out.print("Stack after adding: ");
        stack.display();

        System.out.println("2. Removing element from stack (pop): " + stack.pop());
        System.out.print("Stack after removal: ");
        stack.display();

        System.out.println("3. isEmpty() check: " + stack.isEmpty());

        System.out.println("\n--- Task 2: Remove numbers less than arithmetic mean ---");
        DynamicStack stackForTask2 = new DynamicStack();
        stackForTask2.push(1.0);
        stackForTask2.push(2.0);
        stackForTask2.push(3.0);
        stackForTask2.push(4.0);
        stackForTask2.push(5.0);
        System.out.print("Original stack: ");
        stackForTask2.display();

        ArrayList<Double> elements = stackForTask2.getElements();
        double sum = 0;
        for (double val : elements) {
            sum += val;
        }
        double average = sum / elements.size();
        System.out.println("Arithmetic mean: " + average);

        ArrayList<Double> filtered = new ArrayList<>();
        for (double val : elements) {
            if (val >= average) {
                filtered.add(val);
            }
        }
        stackForTask2.setElements(filtered);
        System.out.print("Stack after removing numbers < arithmetic mean: ");
        stackForTask2.display();

        System.out.println("\n4. Clearing the stack");
        stack.clear();
        stack.display();

        System.out.println("\n========== TASKS 3 AND 4: QUEUE ==========\n");

        DynamicQueue queue = new DynamicQueue();

        System.out.println("1. Adding elements to queue: 10, 20, 30, 40, 50");
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);
        System.out.print("Queue after adding: ");
        queue.display();

        System.out.println("2. Removing element from queue (dequeue): " + queue.dequeue());
        System.out.print("Queue after removal: ");
        queue.display();

        System.out.println("3. isEmpty() check: " + queue.isEmpty());

        System.out.println("\n--- Task 4: Remove all even numbers ---");
        DynamicQueue queueForTask4 = new DynamicQueue();
        queueForTask4.enqueue(1);
        queueForTask4.enqueue(2);
        queueForTask4.enqueue(3);
        queueForTask4.enqueue(4);
        queueForTask4.enqueue(5);
        queueForTask4.enqueue(6);
        queueForTask4.enqueue(7);
        System.out.print("Original queue: ");
        queueForTask4.display();

        LinkedList<Double> queueElements = queueForTask4.getElements();
        LinkedList<Double> oddOnly = new LinkedList<>();
        for (double val : queueElements) {
            if (val % 2 != 0) {
                oddOnly.add(val);
            }
        }
        queueForTask4.setElements(oddOnly);
        System.out.print("Queue after removing even numbers: ");
        queueForTask4.display();

        System.out.println("\n4. Clearing the queue");
        queue.clear();
        queue.display();

        System.out.println("\n========== TASK 5: HEAPIFY ==========\n");

        int[] arr = {3, 5, 9, 6, 8, 20, 10, 12, 18, 9};
        System.out.println("Original array: " + Arrays.toString(arr));

        HeapUtils.buildHeap(arr);
        System.out.println("Array after building max-heap: " + Arrays.toString(arr));

        System.out.println("\nAdditional heapify demonstration:");
        int[] arr2 = {1, 3, 5, 4, 6, 13, 10, 9, 8, 15, 17};
        System.out.println("Original array: " + Arrays.toString(arr2));
        HeapUtils.heapify(arr2, arr2.length, 0);
        System.out.println("After heapify(root): " + Arrays.toString(arr2));
    }
}