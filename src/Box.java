public class Box<T> {
    private T item;

    public void put(T item) {
        if (isFull()) {
            throw new IllegalStateException("Box is full");
        }

        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }

        this.item = item;
    }

    public T take() {
        T result = item;
        item = null;
        return result;
    }

    public boolean isFull() {
        return item != null;
    }
}