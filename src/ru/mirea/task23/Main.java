package ru.mirea.task23;

public final class Main {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Передайте значение x в аргументах командной строки");
            return;
        }
        Variable x = new Variable("x");
        Expression expression = new Add(
                new Subtract(new Multiply(x, x), new Multiply(new Const(2), x)),
                new Const(1));
        try {
            System.out.println(expression.evaluate(Integer.parseInt(args[0])));
        } catch (NumberFormatException e) {
            System.out.println("x должен быть целым 32-битным числом");
        } catch (ArithmeticException e) {
            System.out.println("overflow");
        }
    }
}
