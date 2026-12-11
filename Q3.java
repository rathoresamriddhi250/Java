import java.util.*;

public class Q3 {
    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int d) {
            data = d;
        }
    }

    static Node head = null;
    static Node tail = null;

    static void add(int v) {
        Node newNode = new Node(v);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    static void print() {
        if (head == null) {
            System.out.println("Empty");
            return;
        }
        System.out.print(head.data);
        Node t = head.next;
        while (t != null) {
            System.out.print(" " + t.data);
            t = t.next;
        }
        System.out.println();

        System.out.print(tail.data);
        t = tail.prev;
        while (t != null) {
            System.out.print(" " + t.data);
            t = t.prev;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int v = sc.nextInt();
            add(v);
        }
        int x = sc.nextInt();
        int p = sc.nextInt();

        Node temp = head;
        for (int i = 0; i < p; i++) {
            temp = temp.next;
        }

        Node a = new Node(x);
        a.prev = temp;
        a.next = temp.next;
        if (temp.next != null) {
            temp.next.prev = a;
        } else {
            tail = a;
        }
        temp.next = a;

        print();
    }
}