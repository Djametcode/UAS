
class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class SingleLinkedList {
    Node head;

    public void insert(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    // Insert data setelah node dengan nilai tertentu
    public void insertAfter(int key, int data) {
        Node temp = head;
        while (temp != null && temp.data != key) {
            temp = temp.next;
        }
        if (temp != null) {
            Node newNode = new Node(data);
            newNode.next = temp.next;
            temp.next = newNode;
        } else {
            System.out.println("Data " + key + " tidak ditemukan!");
        }
    }

    // Delete data berdasarkan nilai
    public void delete(int key) {
        Node temp = head, prev = null;

        if (temp != null && temp.data == key) {
            head = temp.next;
            return;
        }

        while (temp != null && temp.data != key) {
            prev = temp;
            temp = temp.next;
        }


        if (temp == null) {
            System.out.println("Data " + key + " tidak ditemukan!");
            return;
        }

        prev.next = temp.next;
    }
    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}

public class LinkedList {
    public static void main(String[] args) {
        SingleLinkedList list = new SingleLinkedList();

        // Data
        int[] numbers = {43, 5, 9, 42, 6, 11, 41, 36, 16, 35, 14, 30, 
                         25, 7, 13, 100, 12, 70, 24, 40};

        // 1. Insert semua angka
        for (int num : numbers) {
            list.insert(num);
        }
        System.out.println("1. Isi Linked List awal:");
        list.display();

        // 2. Insert angka 15 setelah angka 12
        list.insertAfter(12, 15);
        System.out.println("2. Setelah insert 15 setelah angka 12:");
        list.display();

        // 3. Delete angka 24
        list.delete(24);
        System.out.println("3. Setelah delete angka 24:");
        list.display();
    }
}
