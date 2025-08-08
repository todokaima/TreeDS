package org.example;

public interface Position<E> {
    E getElement() throws IllegalStateException;
}
