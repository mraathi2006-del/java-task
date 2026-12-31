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

        System.out.println("Student Registered Successfully");
    }

    void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            System.out.println("Student Registered Successfully");
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;

        System.out.println("Student Registered Successfully");
    }

    void display() {
        if (head == null) {
            System.out.println("No Registrations Available");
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
        boolean found = false;

        while (temp != null) {
            if (temp.data == key) {
                System.out.println("Registration ID " + key + " Found");
                found = true;
                break;
            }

            temp = temp.next;
        }

        if (!found) {
            System.out.println("Registration ID " + key + " Not Found");
        }
    }

    void delete(int key) {
        if (head == null) {
            System.out.println("No Registrations Available");
            return;
        }

        if (head.data == key) {
            head = head.next;
            System.out.println("Registration Cancelled Successfully");
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            if (temp.next.data == key) {
                temp.next = temp.next.next;
                System.out.println("Registration Cancelled Successfully");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Registration ID " + key + " Not Found");
    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        java.util.Scanner sc = new java.util.Scanner(System.in);

        int choice, id;

        do {
            System.out.println("\n1. Register at Beginning");
            System.out.println("2. Register at End");
            System.out.println("3. Cancel Registration");
            System.out.println("4. Search Registration");
            System.out.println("5. Display Registrations");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                
                    System.out.print("Enter Registration ID: ");
                    id = sc.nextInt();
                    list.insertAtBeginning(id);
                    break;

                
                    System.out.print("Enter Registration ID: ");
                    id = sc.nextInt();
                    list.insertAtEnd(id);
                    break;

                
                    System.out.print("Enter Registration ID: ");
                    id = sc.nextInt();
                    list.delete(id);
                    break;

                
                    System.out.print("Enter Registration ID: ");
                    id = sc.nextInt();
                    list.search(id);
                    break;

                
                    System.out.println("Registered Students:");
                    list.display();
                    break;

           
                    System.out.println("Thank You!");
                    break;
                    System.out.println("Invalid Choice");
            }

        } while (choice != 6);

        sc.close();
    }
}
