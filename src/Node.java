public class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }

    static class SinglyLinkedList {
        Node head;

        SinglyLinkedList() {
            this.head = null;
        }

        void addToBeginning(int value) {
            Node newNode = new Node(value);
            newNode.next = head;
            head = newNode;
        }

        void addToEnd(int value) {
            Node newNode = new Node(value);
            if (head == null) {
                head = newNode;
                return;
            }
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }

        void removeLast() {
            if (head == null) {
                System.out.println("List is empty, cannot remove");
                return;
            }
            if (head.next == null) {
                head = null;
                return;
            }
            Node current = head;
            while (current.next.next != null) {
                current = current.next;
            }
            current.next = null;
        }

        void printList() {
            if (head == null) {
                System.out.println("List is empty");
                return;
            }
            Node current = head;
            System.out.print("List: ");
            while (current != null) {
                System.out.print(current.data + " -> ");
                current = current.next;
            }
            System.out.println("null");
        }

        boolean search(int value) {
            Node current = head;
            int position = 0;
            while (current != null) {
                if (current.data == value) {
                    System.out.println("Element " + value + " found at position " + position);
                    return true;
                }
                current = current.next;
                position++;
            }
            System.out.println("Element " + value + " not found");
            return false;
        }

        void insertAtPosition(int value, int position) {
            if (position < 0) {
                System.out.println("Error: position cannot be negative");
                return;
            }
            Node newNode = new Node(value);
            if (position == 0) {
                newNode.next = head;
                head = newNode;
                return;
            }
            Node current = head;
            for (int i = 0; i < position - 1; i++) {
                if (current == null) {
                    System.out.println("Error: position out of bounds");
                    return;
                }
                current = current.next;
            }
            if (current == null) {
                System.out.println("Error: position out of bounds");
                return;
            }
            newNode.next = current.next;
            current.next = newNode;
        }

        void removeByValue(int value) {
            if (head == null) {
                System.out.println("List is empty");
                return;
            }
            if (head.data == value) {
                head = head.next;
                System.out.println("Element " + value + " removed from beginning");
                return;
            }
            Node current = head;
            while (current.next != null && current.next.data != value) {
                current = current.next;
            }
            if (current.next != null) {
                current.next = current.next.next;
                System.out.println("Element " + value + " removed");
            } else {
                System.out.println("Element " + value + " not found");
            }
        }

        void combine(SinglyLinkedList otherList) {
            if (head == null) {
                head = otherList.head;
                return;
            }
            if (otherList.head == null) {
                return;
            }
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = otherList.head;
        }

        void reverse() {
            Node prev = null;
            Node current = head;
            Node next = null;
            while (current != null) {
                next = current.next;
                current.next = prev;
                prev = current;
                current = next;
            }
            head = prev;
        }

        void insertionSort() {
            if (head == null || head.next == null) {
                return;
            }
            Node sorted = null;
            Node current = head;
            while (current != null) {
                Node next = current.next;
                if (sorted == null || sorted.data >= current.data) {
                    current.next = sorted;
                    sorted = current;
                } else {
                    Node temp = sorted;
                    while (temp.next != null && temp.next.data < current.data) {
                        temp = temp.next;
                    }
                    current.next = temp.next;
                    temp.next = current;
                }
                current = next;
            }
            head = sorted;
        }
    }

    public static void main(String[] args) {
        SinglyLinkedList list1 = new SinglyLinkedList();

        System.out.println("=== Singly Linked List Demonstration ===\n");

        System.out.println("1. Adding to beginning: 10, 20, 30");
        list1.addToBeginning(10);
        list1.addToBeginning(20);
        list1.addToBeginning(30);
        list1.printList();

        System.out.println("\n2. Adding to end: 40, 50");
        list1.addToEnd(40);
        list1.addToEnd(50);
        list1.printList();

        System.out.println("\n3. Removing last element");
        list1.removeLast();
        list1.printList();

        System.out.println("\n4. Searching for elements");
        list1.search(10);
        list1.search(100);

        System.out.println("\n5. Inserting 25 at position 2");
        list1.insertAtPosition(25, 2);
        list1.printList();

        System.out.println("\n6. Removing element 20");
        list1.removeByValue(20);
        list1.printList();

        System.out.println("\n7. Combining two lists");
        SinglyLinkedList list2 = new SinglyLinkedList();
        list2.addToEnd(100);
        list2.addToEnd(200);
        list2.addToEnd(300);
        System.out.print("Second list: ");
        list2.printList();

        list1.combine(list2);
        System.out.print("After combining: ");
        list1.printList();

        System.out.println("\n8. Reversing the list");
        list1.reverse();
        list1.printList();

        System.out.println("\n9. Sorting demonstration");
        SinglyLinkedList list3 = new SinglyLinkedList();
        list3.addToEnd(5);
        list3.addToEnd(2);
        list3.addToEnd(8);
        list3.addToEnd(1);
        list3.addToEnd(9);
        System.out.print("Original list: ");
        list3.printList();

        list3.insertionSort();
        System.out.print("After sorting: ");
        list3.printList();
    }
}