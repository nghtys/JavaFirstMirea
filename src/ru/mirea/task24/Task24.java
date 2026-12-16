package ru.mirea.task24;

import javax.swing.SwingUtilities;
import java.awt.GraphicsEnvironment;

public final class Task24 {
    public static void main(String[] args) {
        ComplexAbstractFactory numbers = new ConcreteFactory();
        System.out.println(numbers.createComplex());
        System.out.println(numbers.createComplex(3, -4));

        AbstractChairFactory chairs = new ChairFactory();
        Client client = new Client();
        VictorianChair victorian = chairs.createVictorianChair();
        client.setChair(victorian);
        client.sit();
        System.out.println("Возраст стула: " + victorian.getAge());

        MagicChair magic = chairs.createMagicChair();
        client.sit(magic);
        magic.doMagic();

        FunctionalChair functional = chairs.createFunctionalChair();
        client.sit(functional);
        System.out.println("Сумма: " + functional.sum(4, 7));

        if (!GraphicsEnvironment.isHeadless()) {
            SwingUtilities.invokeLater(() -> new Editor(new CreateTextDocument()).open());
        }
    }
}
