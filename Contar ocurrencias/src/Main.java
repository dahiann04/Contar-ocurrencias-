public class Main {
    public static void main(String[] args) {
        SimpleLinkedList list = new SimpleLinkedList();
        int numBuscado = 5;

        list.add(5);
        list.add(5);
        list.add(8);
        list.add(9);
        list.add(10);

        System.out.println("Lista:");
        list.printList();

        int ocurrencias = list.contarOcurrencias(numBuscado);

        System.out.println(" El Numero de ocurrencias de " + numBuscado + ": " + ocurrencias);
    }
}