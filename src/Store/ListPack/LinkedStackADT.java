package Store.ListPack;

public class LinkedStackADT<E> implements AbstractedLinkedStackADT<E> {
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
    private Node<E> top;
    private int size;

    // constructor
    public LinkedStackADT () {
        this.top = null;
        this.size = 0;
    }
    // Add element to the top of stack
    @Override
    public void push ( E element ) {
        Node<E> newNode = new Node<>(element);
        if (this.top == null) {
            this.top = newNode;
        } else {
            newNode.next = this.top;
            this.top = newNode;
        }

        this.size++;
    }
    // Remove stack's top
    @Override
    public E pop () {
        if (this.top == null) {
            throw new IllegalStateException("Stack is empty");
        }

        E oldE = this.top.element;
        Node<E> tempNode = this.top;
        this.top = this.top.next;
        tempNode.next = null;

        this.size--;
        return oldE;
    }
    // Get the stack's top
    @Override
    public E peek () {
        if (this.top == null) {
            throw new IllegalStateException("Stack is empty");
        }
        return this.top.element;
    }
    // Get the stack's size
    @Override
    public int size () {
        return this.size;
    }
    // Method for check if stack is empty
    @Override
    public boolean isEmpty () {
        if (this.top == null && this.size == 0) {
            return true;
        }
        return false;
    }
    // Build toString method to get full stack
    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();
        Node<E> currentNode = this.top;

        while (currentNode != null) {
            sb.append(currentNode.element.toString()).append("\n");
            currentNode = currentNode.next;
        }

        return sb.toString();
    }

}
