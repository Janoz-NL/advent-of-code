package com.janoz.aoc.collections;

public class Container<T> {

    private T item;

    public void put(T value) {
        item = value;
    }

    public T get() {
        return item;
    }
}
