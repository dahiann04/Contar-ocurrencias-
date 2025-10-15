public class SimpleLinkedList {

    Node head;

    public void add(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public void printList() {
        if (head == null) {
            System.out.println("La lista está vacia.");
            return;
        }

        Node current = head;
        while (current != null) {
            System.out.print(current.data + ",  ");
            current = current.next;
        }
        System.out.println("null");
    }

    public int contarOcurrencias(int x) {
        int contar = 0;
        Node current = head;

        while (current != null) {
            if (current.data == x) {
                contar++;
            }
            current = current.next;
        }
        return contar;
    }
}