package ru.mirea.task18;

public final class Exception1 {
    public void divideWithoutCatch(int divisor) {
        System.out.println(2 / divisor);
    }

    public void divideWithFloatingPoint(double divisor) {
        System.out.println(2.0 / divisor);
    }

    public void exceptionDemo() {
        try {
            divideWithoutCatch(0);
        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero");
        }
    }
}
