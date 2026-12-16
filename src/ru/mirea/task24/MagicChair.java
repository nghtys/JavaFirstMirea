package ru.mirea.task24;

public final class MagicChair implements Chair {
    public void doMagic() {
        System.out.println("Стул поднялся в воздух");
    }

    @Override
    public void sit() {
        System.out.println("Клиент сел на магический стул");
    }
}
