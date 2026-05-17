java.util.Scanner;
class Node {
    int data;
    Node prev,next;
    Node(int data) {
        this.data = data;
        this.prev=null;
        this.next = null;
    }
}
class Main {
    Node first;

    void insert(int value)//7
    {
        Node n = new Node(value);//4000
        if (first == null)
            first = n;
        else {
            Node temp = first;
            while (temp.next != null) 
            {temp = temp.next;}
            temp.next = n;
            n.prev=temp;
        }
    }
    void sn() {
        if (first == null) {
            System.out.println("List is empty");
            return;
        }
             int sum=0;
        Node temp = first;
        while (temp != null) {
            sum+=temp.data;
            temp = temp.next;
        }
        System.out.print(sum);
    }
    public static void main(String args[])
    {
        int value;
        Scanner obj = new Scanner(System.in);
        Main o1 = new Main();
        
        value = obj.nextInt();//5
        while (value != -1)//6!=-1
        {
            o1.insert(value);//6
            value = obj.nextInt();
        }
        o1.sn();
    }
}