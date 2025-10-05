package org.example;

public class MyHashSet<T> {
    private final MyList<T> internalList = new MyList<>();

    public boolean add(T element) {
        if (!internalList.contains(element)) {
            return internalList.add(element);
        }
        return false;
    }

    public boolean remove(T element) {
        return internalList.remove(element);
    }

    public boolean contains(T element) {
        return internalList.contains(element);
    }

    @Override
    public String toString() {
        return internalList.toString();
    }
}