import java.util.*;
class Node
{
    int data;
    Node next, prev;

    Node(int value)
    {
        data = value;
        next = null;
        prev = null;
    }
}
class Main 
{
    Node first = null;

    void insert(int value)
    {
        Node n = new Node(value);
        if (first == null) 
        {
            first = n;
            first.next = first;
            first.prev = first;
        } else
        {
            Node last = first.prev;

            last.next = n;
            n.prev = last;

            n.next = first;
            first.prev = n;
        }
    }

    void display() 
    {
        if (first == null) 
        {
            System.out.println("List is empty");
            return;
        }

        Node temp = first;
        do {
            System.out.print(temp.data + " ");
            temp = temp.next;
        } while (temp != first);
        System.out.println();
    }

    public static void main(String[] args) 
    {
        Scanner obj= new Scanner(System.in);
        Main o1 = new Main();
        int value = obj.nextInt();
        while (value != -1) {
            o1.insert(value);
            value = obj.nextInt();
        }
        o1.display();
    }
}
