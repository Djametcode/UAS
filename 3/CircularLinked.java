class Node {
    int data;
    Node next;
    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class CircularLinked {
    private Node rear;

    public CircularLinked() {
        rear = null;
    }

    public boolean isEmpty() {
        return rear == null;
    }

    public void enqueue(int data) {
        Node newNode = new Node(data);
        if (rear == null) {
            rear = newNode;
            rear.next = rear; // menunjuk ke diri sendiri
        } else {
            newNode.next = rear.next;
            rear.next = newNode;
            rear = newNode;
        }
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue kosong!");
            return -1;
        }

        Node front = rear.next;
        int data = front.data;

        if (rear == front) { // hanya ada satu node
            rear = null;
        } else {
            rear.next = front.next;
        }

        return data;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue kosong!");
            return;
        }
        System.out.print("Isi Circular Queue (LinkedList): ");
        Node temp = rear.next;
        do {
            System.out.print(temp.data + " ");
            temp = temp.next;
        } while (temp != rear.next);
        System.out.println();
    }
}
