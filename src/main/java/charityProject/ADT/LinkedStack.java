package charityProject.ADT;

import charityProject.ADT.StackInterface;

public class LinkedStack<T> implements StackInterface<T> {
    private Node topNode = null;
    private int stackSize = 0;

    @Override
    public void push(T newElement) {
        Node newNode = new Node(newElement);
        
        if(isEmpty()){
        topNode = newNode;
        stackSize++;
        }
        else if(stackSize > 0){
            newNode.next = topNode;
            topNode = newNode;
            stackSize++;
        }
    }

    @Override
    public T pop() {
        
        if(!isEmpty()){
        T topNodeValue = topNode.data;
        topNode = topNode.next;
        stackSize--;
        return topNodeValue;   
        }
        throw new IllegalStateException("Stack is empty");
    }

    @Override
    public T peek() {
        if(!isEmpty()){
        return topNode.data;
        }
        throw new IllegalStateException("Stack is empty");
    }

    @Override
    public boolean isEmpty() {
        return stackSize == 0;
    }

    @Override
    public int getSize() {
        return stackSize;
    }

    @Override
    public void clear() {
        topNode = null;
        stackSize = 0;
    }
    
    
    private class Node{
    
        T data;
        Node next;
        
        Node(T entry){
            this.data = entry;
            this.next = null;
        }
        
        Node(T entry, Node next){
            this.data = entry;
            this.next = next;
        }
    }
}
