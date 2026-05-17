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
void insert(int data) 
{
        Node n = new Node(data);
        if (first == null)
            first = n;
        else {
            Node temp = first;
            while (temp.next != null)
                temp = temp.next;
            temp.next = n;
        }
    }
void delete(int value) 
{
        if (first == null) {
            System.out.println("List is empty");
            return;
        }

        if (first.data == value)
        {
            first = first.next;
            return;
        }

        Node temp = first;
while (temp.next != null && temp.next.data != value) 
        {
            temp = temp.next;
        }
if (temp.next == null)
{
            System.out.println("not found");
            return;
}
temp.next = temp.next.next;
    }
void display()
{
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
        int data = sc.nextInt();
        while (data != -1) {
            obj.insert(data);
            data = sc.nextInt();
        }
        obj.display();
        int value = sc.nextInt();
        obj.delete(value);
        obj.display();
    }
}
