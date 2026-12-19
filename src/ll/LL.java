package ll;

public class LL {
    public static Node insertAtStart(Node head, int data) {
        Node newNode = new Node(data);
        newNode.next = head;

        return newNode;
    }
    public static Node insertAtEnd(Node head, int data) {
        Node newNode = new Node(data);
        if (head == null) {
            return null;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;

        return head;
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);

        head =  insertAtEnd(head, 3);
        head = insertAtStart(head, 4);

        while (head != null) {
            System.out.println(head.value);
            head = head.next;
        }

    }
}
