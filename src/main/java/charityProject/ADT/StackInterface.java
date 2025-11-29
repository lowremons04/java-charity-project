package charityProject.ADT;

public interface StackInterface<T> {
    void push(T newElement);
    T pop();
    T peek();
    boolean isEmpty();
    int getSize();
    void clear();
}
