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
        if (first == null)
            first = n;
        else {
            Node temp = first;
            while (temp.next != null)
                temp = temp.next;
            temp.next = n;
            n.prev = temp;
        }
    }

    void Reverse() 
    {
        if (first == null) 
        return;
        Node temp = first;
        while (temp.next != null)
            temp = temp.next;

        while (temp != null) 
        {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
    }

    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        Main o1 = new Main();
        int value = obj.nextInt();
        while (value != -1) {
            o1.insert(value);
            value = obj.nextInt();
        }
        o1.Reverse();
    }
}
