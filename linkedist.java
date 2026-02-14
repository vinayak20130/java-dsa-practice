public class linkedist {
    public class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int data) {
        Node temp = new Node(data);
        temp.next = head;
        head = temp;
    }

    public void addLast(int data) {
        Node temp = new Node(data);
        if (head == null) {
            tail = head = temp;
            return;
        }
        tail.next = temp;
        tail = temp;
    }

    public void print() {
        if (head == null) {
            System.out.println("ll is empty");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        linkedist ll = new linkedist();
        ll.addFirst(2);
        ll.print();
        ll.addFirst(5);
        ll.print();
        ll.addLast(6);
        ll.print();
    }

}
