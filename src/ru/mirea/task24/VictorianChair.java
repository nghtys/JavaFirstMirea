package ru.mirea.task24;

public final class VictorianChair implements Chair {
    private final int age;

    public VictorianChair(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Возраст не может < 0");
        }
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    @Override
    public void sit() {
        System.out.println("Клиент сел на викторианский стул");
    }
}
