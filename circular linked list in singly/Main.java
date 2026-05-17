import java.util.*;
class Node {
	int data;
	Node next;

	Node(int value)
	{
		data = value;
		next = null;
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
			n.next = first;
		} else
		{
			Node temp = first;
			while (temp.next != first)
				temp = temp.next;
			temp.next = n;
			n.next = first;
		}
	}

	void display()
	{
		if (first == null)
			System.out.println("List is empty");
		Node temp = first;
		do {
			System.out.print(temp.data + " ");
			temp = temp.next;
		} while (temp != first);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Main obj = new Main();
		int value = sc.nextInt();
		while (value != -1) {
			obj.insert(value);
			value = sc.nextInt();
		}
		obj.display();
	}
}
