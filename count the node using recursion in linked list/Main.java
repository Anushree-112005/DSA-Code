import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
       this.data = data;
       this. next = null;
    }
}

public class Main {
    Node first;

    void insert(int data) {
        Node n = new Node(data);
        if (first == null)
            first = n;
        else {
            Node temp = first;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = n;
        }
    }

       void rcount(Node temp, int count) {
        if (temp != null) {
            rcount(temp.next, count+1);
        } else {
            System.out.println(count);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Main obj = new Main();
        int data = sc.nextInt();
         int c=0;
        while (data != -1) {
            obj.insert(data);
            data = sc.nextInt();
        }

        obj.rcount(obj.first,c);
        
    }
}
