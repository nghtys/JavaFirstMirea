package ru.mirea.task24;

public final class FunctionalChair implements Chair {
    public int sum(int a, int b) {
        return a + b;
    }

    @Override
    public void sit() {
        System.out.println("Клиент сел на многофункциональный стул");
    }
}
