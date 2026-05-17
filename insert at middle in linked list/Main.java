import java.util.Scanner;

class Node 
{
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Main
{
    Node first;

    void insert(int data) 
    {
        Node n = new Node(data);
        if (first == null)
            first = n;
        else {
            Node temp = first;
            while (temp.next != null) 
            {
                temp = temp.next;
            }
            temp.next = n;
        }
    }

    void  insp(int data, int pos)
    {
        Node n = new Node(data);
        if (pos == 1) {
            n.next = first;
            first = n;
            return;
        }

        Node temp = first;
        for (int i = 1; i < pos - 1; i++) {
            if (temp == null) {
                System.out.println("out of range");
                return;
            }
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("out of range");
            return;
        }

        n.next = temp.next;
        temp.next = n;
    }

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
public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Main obj = new Main();
        int data = sc.nextInt();
        while (data != -1) {
            obj.insert(data);
            data = sc.nextInt();
        }
        obj.display();
        int ndata = sc.nextInt();
        int pos = sc.nextInt();
        obj.insp(ndata, pos);
        obj.display();
    }
}
