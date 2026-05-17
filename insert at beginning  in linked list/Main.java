import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Main {
    Node first;

    // Insert at the beginning
    void insertAtBegin(int data) {
        Node n = new Node(data);
        n.next = first;
        first = n;
    }

    // Display the linked list
    void display() {
        if (first == null) {
            System.out.println("List is empty");
            return;
        }
        Node temp = first;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Main obj = new Main();

        System.out.println("");
        int data = sc.nextInt();

        while (data != -1) {
            obj.insertAtBegin(data);
            data = sc.nextInt();
        }

        System.out.print("");
        obj.display();

        sc.close();
    }
}