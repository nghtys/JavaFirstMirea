package ru.mirea.task17;

interface ProductList {
    void add(Product product);

    boolean remove(int id);

    Product find(int id);

    void printAll();

    void clear();

    boolean isEmpty();
}
