package Store.ListPack;

public class ConcreteQueue<E>
{
    private class Node<E>{
        // attributes
        private E element;
        private Node<E> next;

        // constructor
        public Node ( E element ) {
            this.element = element;
            this.next = null;
        }
    }

    // attributes
    // Reference to the first node and the last node in the queue
    private Node<E> front;
    private Node<E> rear;
    // The current number of elements in the queue
    private int size;

    // constructor
    public ConcreteQueue (){
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void enqueue ( E element ) {
        Node<E> newNode = new Node<>(element);

        // if the queue is empty
        if (front == null && rear == null) {
            this.front = newNode;
            this.rear = newNode;
        } else { // if the queue is not empty
            this.rear.next = newNode;
            this.rear = newNode;
        }

        this.size++;
    }

    public E dequeue() {
        // if the queue is empty
        if (front == null && rear == null) {
            throw new IllegalStateException("Queue is empty");
        }

        E oldElement = this.front.element;

        if (front == rear){ // if the queue has only one element
            this.front = null;
            this.rear = null;
        } else { // if the queue has more than one element
            Node<E> tempNode = this.front;
            this.front = this.front.next;
            tempNode.next = null;
        }

        this.size--;
        return oldElement;
    }

    public E peek() {
        // if the queue is empty
        if (front == null && rear == null) {
            throw new IllegalStateException("Queue is empty");
        }

        return this.front.element;
    }

    public int size () {
        return this.size;
    }

    public boolean isEmpty () {
        if (this.front == null && this.rear == null) {
            return true;
        }
        return false;
    }

    public String toString () {
        StringBuilder result = new StringBuilder();
        Node<E> tempNode = this.front;
        while (tempNode != null) {
            result.append(tempNode.element.toString());
            result.append("\n");
            tempNode = tempNode.next;
        }

        result.append("]");
        return result.toString();
    }

}
