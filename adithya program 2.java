
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    Node head;

    void insertAtBeginning(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    void display() {
        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    void search(int key) {
        Node temp = head;
        int position = 1;
        boolean found = false;

        while (temp != null) {
            if (temp.data == key) {
                System.out.println("Patient Found!");
                System.out.println("Patient ID: " + key);
                System.out.println("Queue Position: " + position);
                found = true;
                break;
            }