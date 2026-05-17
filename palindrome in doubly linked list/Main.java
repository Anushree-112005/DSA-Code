import java.util.*;

class Node {
    int data;
    Node prev, next;

    Node(int value) {
        data = value;
        prev = null;
        next = null;
    }
}

class Main {
    Node first;

    void insert(int value) {
        Node n = new Node(value);
        if (first == null) {
            first = n;
        } else {
            Node temp = first;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = n;
            n.prev = temp;
        }
    }

    void cp() {
        Node s = first;
        Node e = first;
        int flag = 1;

        while (e.next != null) {
            e = e.next;
        }

        while (s != e && e.next != s) {
            if (s.data != e.data) {
                flag = 0;
                break;
            }
            s = s.next;
            e = e.prev;
        }

        if (flag == 1)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }

    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        Main o1 = new Main();

        int value = obj.nextInt();
        while (value != -1) {
            o1.insert(value);
            value = obj.nextInt();
        }

        o1.cp();
    }
}
